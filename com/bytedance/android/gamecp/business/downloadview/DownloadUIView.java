package com.bytedance.android.gamecp.business.downloadview;

import X.AnonymousClass1201;
import X.C11SK;
import X.C11SL;
import X.C11TU;
import X.C11TV;
import X.C11TW;
import X.C11U6;
import X.C11V9;
import X.C11VB;
import X.C1296290jjE;
import X.C19540711Qk;
import X.C19545211Sd;
import X.C19546111Sm;
import X.C19546211Sn;
import X.C19546611Sr;
import X.C19546711Ss;
import X.C19546811St;
import X.C19603511g6;
import X.C19603611g7;
import X.C19603711g8;
import X.C19603811g9;
import X.C826900WPd;
import X.C970810bGG;
import X.InterfaceC19546311So;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.gamecp.base.core.service.depend.InstalledFinishData;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.api.response.GamePlatformInfo;
import com.bytedance.android.gamecp.business.download.DownloadActionHelper;
import com.bytedance.android.gamecp.business.download.DownloadInfoFactory;
import com.bytedance.android.gamecp.business.downloadview.hande.DownloadEventListenerWrapper;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.image.ImageUrlRedirectUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS615S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes35.dex */
public final class DownloadUIView implements AnonymousClass1201, C11SK {
    public GameDownloadEngine a;
    public LynxContext b;
    public int c;
    public float d;
    public int e;
    public boolean h;
    public C19546211Sn j;
    public InterfaceC19546311So k;
    public String f = "";
    public String g = "";
    public String i = "[]";
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(50));

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LLJJ(int i) {
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void R(int i) {
    }

    @Override // X.C11SK
    public final void m1() {
        LJIIJ(this, -2, 0.0f, 0, null, 14);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onCancel() {
        LJIIJ(this, 4, 0.0f, 0, null, 14);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onReady() {
        LJIIJ(this, 0, 0.0f, 0, null, 14);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onUpdate() {
        LJIIJ(this, 7, 0.0f, 0, null, 14);
    }

    @Override // X.C11SK
    public final void u1() {
        LJIIJ(this, -1, 0.0f, 0, null, 14);
    }

    @Override // X.AnonymousClass1201
    public final void destroy() {
        C19546211Sn c19546211Sn;
        if (!TextUtils.isEmpty(this.g) && (c19546211Sn = this.j) != null) {
            String key = this.g;
            Intrinsics.checkNotNull(c19546211Sn);
            Intrinsics.checkNotNullParameter(key, "key");
            CopyOnWriteArrayList<C11VB> copyOnWriteArrayList = C11V9.LIZ.get(key);
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.remove(c19546211Sn);
            }
        }
        LJIIIIZZ("lynx destroy");
        GameDownloadEngine gameDownloadEngine = this.a;
        if (gameDownloadEngine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadEngine");
            gameDownloadEngine = null;
        }
        gameDownloadEngine.LJ("destroy");
        ((List) gameDownloadEngine.q.getValue()).clear();
        gameDownloadEngine.h = null;
        Disposable disposable = gameDownloadEngine.r;
        if (disposable != null && disposable.isDisposed()) {
            C19540711Qk.LIZ.LJIIJ(gameDownloadEngine.a, gameDownloadEngine.g);
        } else {
            Disposable disposable2 = gameDownloadEngine.r;
            if (disposable2 != null) {
                disposable2.dispose();
            }
        }
        DownloadActionHelper downloadActionHelperRemove = DownloadActionHelper.LJI.remove(String.valueOf(Integer.valueOf(gameDownloadEngine.LIZIZ())));
        if (downloadActionHelperRemove != null && !downloadActionHelperRemove.LIZ.isDisposed()) {
            downloadActionHelperRemove.LIZ.dispose();
        }
    }

    @Override // X.AnonymousClass1201
    public final void LJI(InterfaceC19546311So interfaceC19546311So) {
        this.k = interfaceC19546311So;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJJI(String str) {
        LJIIJ(this, 3, 0.0f, 0, null, 14);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onError(int i) {
        LJIIJ(this, 5, 0.0f, i, null, 10);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onInstalled(InstalledFinishData installedFinishData) {
        Intrinsics.checkNotNullParameter(installedFinishData, "installedFinishData");
        LJIIJ(this, 6, 0.0f, 0, null, 14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ReadableMap LJIIIZ(HashMap map) {
        if (map instanceof ReadableMap) {
            return (ReadableMap) map;
        }
        JavaOnlyMap javaOnlyMapFrom = JavaOnlyMap.from(map);
        Intrinsics.checkNotNullExpressionValue(javaOnlyMapFrom, "from(...)");
        return javaOnlyMapFrom;
    }

    public final void LJIIIIZZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadUIView ");
        sb.append(str);
        C1296290jjE.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJJLIIIIJ(ProgressData progressData) {
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        LJIIJ(this, 2, C11U6.LJI(progressData), 0, progressData.getDownloadRedeemText(), 4);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJJLIIIJJI(ProgressData progressData) {
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        LJIIJ(this, 1, C11U6.LJI(progressData), 0, null, 12);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJIJJ(int i) {
        switch (i) {
            case -2:
            case -1:
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                break;
            default:
                LJIIJ(this, i, 0.0f, 0, null, 14);
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [X.11Sn, X.11VB, java.lang.Object] */
    @Override // X.AnonymousClass1201
    public final void LIZ(HashMap<String, Object> paramsValue) {
        C19545211Sd second;
        C19546211Sn c19546211Sn;
        Intrinsics.checkNotNullParameter(paramsValue, "paramsValue");
        GameDownloadEngine gameDownloadEngine = this.a;
        if (gameDownloadEngine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadEngine");
            gameDownloadEngine = null;
        }
        if (gameDownloadEngine.p) {
            return;
        }
        final ReadableMap readableMapLJIIIZ = LJIIIZ(paramsValue);
        GameDownloadEngine gameDownloadEngine2 = this.a;
        if (gameDownloadEngine2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadEngine");
            gameDownloadEngine2 = null;
        }
        Object interceptor = this.l.getValue();
        gameDownloadEngine2.getClass();
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (!((List) gameDownloadEngine2.q.getValue()).contains(interceptor)) {
            ((List) gameDownloadEngine2.q.getValue()).add(interceptor);
        }
        GameDownloadEngine gameDownloadEngine3 = this.a;
        if (gameDownloadEngine3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadEngine");
            gameDownloadEngine3 = null;
        }
        gameDownloadEngine3.p = true;
        gameDownloadEngine3.LIZJ();
        String key = readableMapLJIIIZ.getString("downloadInfoKey");
        if (TextUtils.isEmpty(key)) {
            LynxContext lynxContext = this.b;
            if (lynxContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lynxContext");
                lynxContext = null;
            }
            Context context = lynxContext.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            key = C11V9.LJ.get(Integer.valueOf(C11V9.LJ(context)));
        }
        if (!TextUtils.isEmpty(this.g) && (c19546211Sn = this.j) != null) {
            String key2 = this.g;
            Intrinsics.checkNotNull(c19546211Sn);
            Intrinsics.checkNotNullParameter(key2, "key");
            CopyOnWriteArrayList<C11VB> copyOnWriteArrayList = C11V9.LIZ.get(key2);
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.remove(c19546211Sn);
            }
        }
        Intrinsics.checkNotNull(key);
        this.g = key;
        Intrinsics.checkNotNullParameter(key, "key");
        Triple<GamePlatformInfo, C19545211Sd, Throwable> triple = C11V9.LIZIZ.get(key);
        if (triple != null && (second = triple.getSecond()) != null) {
            LJIIJJI((C19545211Sd) new Pair(triple.getFirst(), C11V9.LIZJ(second)).getSecond(), readableMapLJIIIZ);
            return;
        }
        ?? r1 = new C11VB() { // from class: X.11Sn
            @Override // X.C11VB
            public final void onError(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.C11VB
            public final void LIZ(GamePlatformInfo gamePlatformInfo, C19545211Sd downloadInfo) {
                Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
                this.LIZ.LJIIJJI(downloadInfo, readableMapLJIIIZ);
            }
        };
        this.j = r1;
        String str = this.g;
        Intrinsics.checkNotNull(r1);
        C11V9.LIZ(str, r1);
    }

    @Override // X.AnonymousClass1201
    public final void LIZIZ(HashMap<String, Object> params) {
        C11TU c11tu;
        ReadableMap map;
        Intrinsics.checkNotNullParameter(params, "params");
        GameDownloadEngine gameDownloadEngine = this.a;
        if (gameDownloadEngine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadEngine");
            gameDownloadEngine = null;
        }
        ReadableMap params2 = LJIIIZ(params);
        Intrinsics.checkNotNullParameter(params2, "params");
        C11TV c11tvLIZIZ = C19546611Sr.LIZIZ("readyButton", params2);
        C11TV c11tvLIZIZ2 = C19546611Sr.LIZIZ("defaultButton", params2);
        C11TV c11tvLIZIZ3 = C19546611Sr.LIZIZ("noDataButton", params2);
        C11TV c11tvLIZIZ4 = C19546611Sr.LIZIZ("pauseButton", params2);
        C11TV c11tvLIZIZ5 = C19546611Sr.LIZIZ("downloadedButton", params2);
        C11TV c11tvLIZIZ6 = C19546611Sr.LIZIZ("installedButton", params2);
        C11TV c11tvLIZIZ7 = C19546611Sr.LIZIZ("errorButton", params2);
        C11TV c11tvLIZIZ8 = C19546611Sr.LIZIZ("waitWifiButton", params2);
        C11TV c11tvLIZIZ9 = C19546611Sr.LIZIZ("updateButton", params2);
        C11TV c11tvLIZIZ10 = C19546611Sr.LIZIZ("unSupportButton", params2);
        C11TV c11tvLIZIZ11 = C19546611Sr.LIZIZ("progressButton", params2);
        try {
            map = params2.getMap("downloadButtonAnimTipInfo");
            GameCPLogger.LIZJ("LynxDownload", "parseAnimTipInfo: downloadButtonAnimTipInfo \n " + map);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.dow4.DownloadBeans", "parseAnimTipInfo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (map != null) {
            C19603711g8 c19603711g8LIZLLL = C19546611Sr.LIZLLL(map.getMap("text"));
            C11TW c11twLIZJ = C19546611Sr.LIZJ(map.getMap("icon"));
            if (c19603711g8LIZLLL != null || c11twLIZJ != null) {
                c11tu = new C11TU(c19603711g8LIZLLL, c11twLIZJ);
                C19603811g9 c19603811g9 = new C19603811g9(c11tvLIZIZ, c11tvLIZIZ2, c11tvLIZIZ3, c11tvLIZIZ4, c11tvLIZIZ5, c11tvLIZIZ6, c11tvLIZIZ7, c11tvLIZIZ8, c11tvLIZIZ9, c11tvLIZIZ10, c11tvLIZIZ11, c11tu);
                gameDownloadEngine.getClass();
                gameDownloadEngine.f = c19603811g9;
                gameDownloadEngine.b.LIZJ(c19603811g9);
                gameDownloadEngine.LIZJ();
                gameDownloadEngine.LIZ();
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        c11tu = null;
        C19603811g9 c19603811g92 = new C19603811g9(c11tvLIZIZ, c11tvLIZIZ2, c11tvLIZIZ3, c11tvLIZIZ4, c11tvLIZIZ5, c11tvLIZIZ6, c11tvLIZIZ7, c11tvLIZIZ8, c11tvLIZIZ9, c11tvLIZIZ10, c11tvLIZIZ11, c11tu);
        gameDownloadEngine.getClass();
        gameDownloadEngine.f = c19603811g92;
        gameDownloadEngine.b.LIZJ(c19603811g92);
        gameDownloadEngine.LIZJ();
        gameDownloadEngine.LIZ();
    }

    @Override // X.AnonymousClass1201
    public final void LIZLLL(HashMap<String, Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx setDownloadText params=");
        sb.append(params);
        LJIIIIZZ(StringBuilderCache.release(sb));
        GameDownloadEngine gameDownloadEngine = this.a;
        if (gameDownloadEngine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadEngine");
            gameDownloadEngine = null;
        }
        ReadableMap params2 = LJIIIZ(params);
        Intrinsics.checkNotNullParameter(params2, "params");
        String string = params2.getString("errorText", C826900WPd.LJIIJ(R.string.__res_0x7f11ac38));
        String string2 = params2.getString("readyText", C826900WPd.LJIIJ(R.string.__res_0x7f11ac3c));
        Intrinsics.checkNotNull(string2);
        String string3 = params2.getString("defaultText", string2);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = params2.getString("noDataText", string2);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String string5 = params2.getString("pauseText", C826900WPd.LJIIJ(R.string.__res_0x7f11ac3b));
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        String string6 = params2.getString("downloadedText", C826900WPd.LJIIJ(R.string.__res_0x7f11ac39));
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        String string7 = params2.getString("installedText", C826900WPd.LJIIJ(R.string.__res_0x7f11ac3a));
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        Intrinsics.checkNotNull(string);
        String string8 = params2.getString("waitWifiText", string);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        String string9 = params2.getString("updateText", C826900WPd.LJIIJ(R.string.__res_0x7f11ac3d));
        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
        String string10 = params2.getString("unSupportText", C826900WPd.LJIIJ(R.string.__res_0x7f113589));
        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
        String string11 = params2.getString("progressText", C826900WPd.LJIIJ(R.string.__res_0x7f11ac3f));
        Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
        C19546111Sm c19546111Sm = new C19546111Sm(string2, string3, string4, string5, string6, string7, string, string8, string9, string10, string11);
        gameDownloadEngine.getClass();
        gameDownloadEngine.e = c19546111Sm;
        gameDownloadEngine.b.LIZLLL(c19546111Sm);
        gameDownloadEngine.LIZJ();
        gameDownloadEngine.LIZ();
    }

    @Override // X.AnonymousClass1201
    public final void LJ(HashMap<String, Object> params) throws NumberFormatException {
        String strRedirectUrl;
        int iIntValue;
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx setDownloadUIStyle params=");
        sb.append(params);
        LJIIIIZZ(StringBuilderCache.release(sb));
        GameDownloadEngine gameDownloadEngine = this.a;
        if (gameDownloadEngine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadEngine");
            gameDownloadEngine = null;
        }
        LynxContext lynxContext = this.b;
        if (lynxContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxContext");
            lynxContext = null;
        }
        ReadableMap params2 = LJIIIZ(params);
        Intrinsics.checkNotNullParameter(lynxContext, "lynxContext");
        Intrinsics.checkNotNullParameter(params2, "params");
        String string = params2.getString("prefixIcon", "");
        Intrinsics.checkNotNull(string);
        if (string.length() <= 0 || (strRedirectUrl = ImageUrlRedirectUtils.redirectUrl(lynxContext, string)) == null) {
            strRedirectUrl = "";
        }
        String string2 = params2.getString("normalTextColor", "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        int iLIZ = C970810bGG.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"), string2);
        String string3 = params2.getString("normalTextColorSub", "");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        int iLIZ2 = C970810bGG.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B2FFFFFF"), string3);
        String string4 = params2.getString("normalBgColor", "");
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        int iLIZ3 = C970810bGG.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"), string4);
        String string5 = params2.getString("progressTextColor", "");
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        int iLIZ4 = C970810bGG.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"), string5);
        String string6 = params2.getString("progressTextColorSub", "");
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        int iLIZ5 = C970810bGG.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B2FFFFFF"), string6);
        String string7 = params2.getString("progressBgColor", "");
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        int iLIZ6 = C970810bGG.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57FE2C55"), string7);
        String string8 = params2.getString("progressColor", "");
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        int iLIZ7 = C970810bGG.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"), string8);
        String string9 = params2.getString("disabledBgColor", "");
        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
        int iLIZ8 = C970810bGG.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1618230D"), string9);
        String string10 = params2.getString("disabledTextColor", "");
        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
        int iLIZ9 = C970810bGG.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"), string10);
        String string11 = params2.getString("disabledTextColorSub", "");
        Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
        int iLIZ10 = C970810bGG.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#37161823"), string11);
        int iLIZIZ = C826900WPd.LIZIZ(params2.getInt("borderRadius", 4));
        int iLIZIZ2 = C826900WPd.LIZIZ(params2.getInt("iconWidth", 0));
        int iLIZIZ3 = C826900WPd.LIZIZ(params2.getInt("iconHeight", 0));
        int iLIZIZ4 = C826900WPd.LIZIZ(params2.getInt("iconRightMargin", 0));
        float f = params2.getInt("textSize", 15);
        float f2 = params2.getInt("textSizeSub", 15);
        int i = params2.getInt("textSizeUnit", 2);
        int i2 = params2.getInt("textSizeUnitSub", 2);
        int i3 = params2.getInt("fontWeight", 0);
        int i4 = params2.getInt("fontWeightSub", 0);
        int iLIZJ = UtilityKotlinExtentionsKt.LIZJ(params2.getInt("subTextLeftMargin", 4));
        boolean z = params2.getBoolean("goneIfNoData", false);
        ArrayList<Object> arrayListAsArrayList = params2.getArray("iconShowStatus", new JavaOnlyArray()).asArrayList();
        Intrinsics.checkNotNullExpressionValue(arrayListAsArrayList, "asArrayList(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListAsArrayList, 10));
        Iterator<Object> it = arrayListAsArrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            try {
                if (next instanceof Number) {
                    iIntValue = ((Number) next).intValue();
                } else {
                    iIntValue = Integer.parseInt(next.toString());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.dow4.dow29", "f", "java/lang/Exception", ProfileManager.VERSION);
                iIntValue = 0;
            }
            arrayList.add(Integer.valueOf(iIntValue));
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        if (mutableList.isEmpty()) {
            mutableList.add(0);
        }
        C19603611g7 c19603611g7 = new C19603611g7(iLIZ, iLIZ2, iLIZ3, iLIZ4, iLIZ5, iLIZ6, iLIZ7, iLIZ8, iLIZ9, iLIZ10, iLIZIZ, strRedirectUrl, iLIZIZ2, iLIZIZ3, mutableList, iLIZIZ4, f, i, i3, f2, i2, i4, iLIZJ, z);
        gameDownloadEngine.getClass();
        gameDownloadEngine.d = c19603611g7;
        gameDownloadEngine.b.LIZIZ(c19603611g7);
        gameDownloadEngine.LIZJ();
        gameDownloadEngine.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0365 A[Catch: Exception -> 0x03a2, TRY_LEAVE, TryCatch #4 {Exception -> 0x03a2, blocks: (B:153:0x035e, B:156:0x0365, B:161:0x037a, B:162:0x037e, B:167:0x038b, B:168:0x038f), top: B:193:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03bc  */
    @Override // X.AnonymousClass1201
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(java.util.HashMap<java.lang.String, java.lang.Object> r53) {
        /*
            Method dump skipped, instructions count: 958
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.downloadview.DownloadUIView.LJFF(java.util.HashMap):void");
    }

    public final void LJIIJJI(C19545211Sd c19545211Sd, ReadableMap readableMap) {
        c19545211Sd.LJJLIL = true;
        c19545211Sd.LJJLJ = true;
        c19545211Sd.LJLILLLLZI = readableMap.getString("adRefer", "");
        c19545211Sd.LJFF = readableMap.getString("page", "");
        GameDownloadEngine gameDownloadEngine = this.a;
        if (gameDownloadEngine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadEngine");
            gameDownloadEngine = null;
        }
        gameDownloadEngine.LJI(c19545211Sd, null);
    }

    @Override // X.AnonymousClass1201
    public final View createView(Context context, Object lynxContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lynxContext, "lynxContext");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx createView context=");
        sb.append(context);
        LJIIIIZZ(StringBuilderCache.release(sb));
        this.b = (LynxContext) lynxContext;
        C19603511g6 c19603511g6 = new C19603511g6(context);
        GameDownloadEngine gameDownloadEngine = new GameDownloadEngine(context, c19603511g6);
        this.a = gameDownloadEngine;
        gameDownloadEngine.h = this;
        return c19603511g6.LIZ;
    }

    @Override // X.AnonymousClass1201
    public final void LIZJ(HashMap paramsValue, final C19546811St c19546811St) {
        boolean z;
        Intrinsics.checkNotNullParameter(paramsValue, "paramsValue");
        ReadableMap readableMapLJIIIZ = LJIIIZ(paramsValue);
        final String string = readableMapLJIIIZ.getString("viewTrackInfo", "");
        final String string2 = readableMapLJIIIZ.getString("monitorLinkInfo", "");
        final String string3 = readableMapLJIIIZ.getString("reportParams", "");
        final String string4 = readableMapLJIIIZ.getString("logExtra", "");
        final String string5 = readableMapLJIIIZ.getString("requestExtra", "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx performDownloadAction viewTrackInfo is null=");
        if (string != null && string.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        sb.append(z);
        LJIIIIZZ(StringBuilderCache.release(sb));
        ThreadUtils.LIZJ(new Runnable() { // from class: com.bytedance.android.gamecp.business.downloadview.DownloadUIView$performDownloadAction$1
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() throws JSONException, NumberFormatException {
                Function2<Boolean, Pair<Integer, String>, Unit> function2LIZ;
                GameDownloadEngine gameDownloadEngine = this.a.a;
                if (gameDownloadEngine == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("downloadEngine");
                    gameDownloadEngine = null;
                }
                String str = string;
                String str2 = string2;
                String str3 = string3;
                String str4 = string4;
                String str5 = string5;
                ALambdaS615S0200000_39 aLambdaS615S0200000_39 = new ALambdaS615S0200000_39(this.a, c19546811St, 0);
                gameDownloadEngine.getClass();
                DownloadEventListenerWrapper downloadEventListenerWrapper = gameDownloadEngine.o;
                if (downloadEventListenerWrapper != null) {
                    function2LIZ = downloadEventListenerWrapper.LIZ(gameDownloadEngine.l, aLambdaS615S0200000_39);
                } else {
                    function2LIZ = aLambdaS615S0200000_39;
                }
                if ((gameDownloadEngine.d == null || gameDownloadEngine.e == null) && gameDownloadEngine.f == null) {
                    Pair<Integer, String> pair = new Pair<>(1, "no ui style");
                    function2LIZ.invoke(Boolean.FALSE, pair);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("performDownloadAction msg=");
                    sb2.append(pair);
                    gameDownloadEngine.LJFF(StringBuilderCache.release(sb2));
                    return;
                }
                if (gameDownloadEngine.p && gameDownloadEngine.g == null) {
                    aLambdaS615S0200000_39.invoke(Boolean.FALSE, new Pair(1, "wait for downloadInfo"));
                    return;
                }
                C19545211Sd c19545211Sd = gameDownloadEngine.g;
                if (c19545211Sd == null) {
                    Pair<Integer, String> pair2 = new Pair<>(1, "no downloadInfo");
                    function2LIZ.invoke(Boolean.FALSE, pair2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("performDownloadAction msg=");
                    sb3.append(pair2);
                    gameDownloadEngine.LJFF(StringBuilderCache.release(sb3));
                    return;
                }
                Intrinsics.checkNotNull(c19545211Sd);
                if (!C11U6.LJII(c19545211Sd.LJJJIL)) {
                    Pair<Integer, String> pair3 = new Pair<>(7, "unsupported");
                    function2LIZ.invoke(Boolean.FALSE, pair3);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("performDownloadAction msg=");
                    sb4.append(pair3);
                    gameDownloadEngine.LJFF(StringBuilderCache.release(sb4));
                    return;
                }
                C19545211Sd c19545211Sd2 = gameDownloadEngine.g;
                Intrinsics.checkNotNull(c19545211Sd2);
                if (GameDownloadEngine.LIZLLL(c19545211Sd2)) {
                    Pair<Integer, String> pair4 = new Pair<>(1, "download info error");
                    function2LIZ.invoke(Boolean.FALSE, pair4);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("performDownloadAction msg=");
                    sb5.append(pair4);
                    gameDownloadEngine.LJFF(StringBuilderCache.release(sb5));
                    return;
                }
                for (C11SL c11sl : (List) gameDownloadEngine.q.getValue()) {
                    C19545211Sd c19545211Sd3 = gameDownloadEngine.g;
                    Intrinsics.checkNotNull(c19545211Sd3);
                    c11sl.LIZ(c19545211Sd3);
                }
                if (!TextUtils.isEmpty(str)) {
                    gameDownloadEngine.LJ("performDownloadAction viewTrackInfo is non-empty");
                    DownloadInfoFactory downloadInfoFactory = DownloadInfoFactory.LIZ;
                    if (str == null) {
                        str = "";
                    }
                    HashMap mapLJI = DownloadInfoFactory.LJI(str);
                    if (!mapLJI.isEmpty()) {
                        C19545211Sd c19545211Sd4 = gameDownloadEngine.g;
                        Intrinsics.checkNotNull(c19545211Sd4);
                        c19545211Sd4.LIZIZ.clear();
                        for (Map.Entry entry : mapLJI.entrySet()) {
                            C19545211Sd c19545211Sd5 = gameDownloadEngine.g;
                            Intrinsics.checkNotNull(c19545211Sd5);
                            c19545211Sd5.LIZIZ.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
                if (!TextUtils.isEmpty(str2)) {
                    gameDownloadEngine.LJ("performDownloadAction monitorLinkInfo is non-empty");
                    DownloadInfoFactory downloadInfoFactory2 = DownloadInfoFactory.LIZ;
                    if (str2 == null) {
                        str2 = "";
                    }
                    HashMap mapLJI2 = DownloadInfoFactory.LJI(str2);
                    if (!mapLJI2.isEmpty()) {
                        C19545211Sd c19545211Sd6 = gameDownloadEngine.g;
                        Intrinsics.checkNotNull(c19545211Sd6);
                        c19545211Sd6.LIZLLL.clear();
                        for (Map.Entry entry2 : mapLJI2.entrySet()) {
                            C19545211Sd c19545211Sd7 = gameDownloadEngine.g;
                            Intrinsics.checkNotNull(c19545211Sd7);
                            HashMap<String, String> map = c19545211Sd7.LIZLLL;
                            Object key = entry2.getKey();
                            Object value = entry2.getValue();
                            if (value == null) {
                                value = "";
                            }
                            map.put(key, value);
                        }
                    }
                }
                if (!TextUtils.isEmpty(str3)) {
                    gameDownloadEngine.LJ("performDownloadAction reportParams is non-empty");
                    DownloadInfoFactory downloadInfoFactory3 = DownloadInfoFactory.LIZ;
                    if (str3 == null) {
                        str3 = "";
                    }
                    HashMap mapLJI3 = DownloadInfoFactory.LJI(str3);
                    if (!mapLJI3.isEmpty()) {
                        C19545211Sd c19545211Sd8 = gameDownloadEngine.g;
                        Intrinsics.checkNotNull(c19545211Sd8);
                        c19545211Sd8.LIZJ.clear();
                        for (Map.Entry entry3 : mapLJI3.entrySet()) {
                            C19545211Sd c19545211Sd9 = gameDownloadEngine.g;
                            Intrinsics.checkNotNull(c19545211Sd9);
                            HashMap<String, String> map2 = c19545211Sd9.LIZJ;
                            Object key2 = entry3.getKey();
                            Object value2 = entry3.getValue();
                            if (value2 == null) {
                                value2 = "";
                            }
                            map2.put(key2, value2);
                        }
                    }
                }
                if (!TextUtils.isEmpty(str4)) {
                    gameDownloadEngine.LJ("performDownloadAction logExtra is non-empty");
                    DownloadInfoFactory downloadInfoFactory4 = DownloadInfoFactory.LIZ;
                    if (str4 == null) {
                        str4 = "";
                    }
                    HashMap mapLJI4 = DownloadInfoFactory.LJI(str4);
                    if (!mapLJI4.isEmpty()) {
                        C19545211Sd c19545211Sd10 = gameDownloadEngine.g;
                        Intrinsics.checkNotNull(c19545211Sd10);
                        Map<String, String> map3 = c19545211Sd10.LJJJI;
                        if (map3 != null) {
                            map3.clear();
                        }
                        for (Map.Entry entry4 : mapLJI4.entrySet()) {
                            C19545211Sd c19545211Sd11 = gameDownloadEngine.g;
                            Intrinsics.checkNotNull(c19545211Sd11);
                            Map<String, String> map4 = c19545211Sd11.LJJJI;
                            if (map4 != 0) {
                                Object key3 = entry4.getKey();
                                Object value3 = entry4.getValue();
                                if (value3 == null) {
                                    value3 = "";
                                }
                                map4.put(key3, value3);
                            }
                        }
                    }
                }
                gameDownloadEngine.LJ("performDownloadAction downloadHelper.clickDownload start");
                DownloadActionHelper downloadActionHelper = (DownloadActionHelper) gameDownloadEngine.i.getValue();
                Context context = gameDownloadEngine.a;
                C19545211Sd c19545211Sd12 = gameDownloadEngine.g;
                Intrinsics.checkNotNull(c19545211Sd12);
                downloadActionHelper.LIZIZ(context, c19545211Sd12, str5, new ALambdaS615S0200000_39(gameDownloadEngine, (GameDownloadEngine) function2LIZ, (Function2<? super Boolean, ? super Pair<Integer, String>, Unit>) 1), true);
            }
        });
    }

    @Override // X.AnonymousClass1201
    public final void LJII(HashMap params, C19546711Ss c19546711Ss) {
        Intrinsics.checkNotNullParameter(params, "params");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.put("downloadStatus", Integer.valueOf(this.c));
        javaOnlyMap.put("process", Float.valueOf(this.d));
        javaOnlyMap.put("errorCode", Integer.valueOf(this.e));
        javaOnlyMap.put("downloadRedeemText", this.f);
        if (c19546711Ss != null) {
            c19546711Ss.LIZ(0, javaOnlyMap);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx getCurrentDownloadState params=");
        sb.append(javaOnlyMap);
        LJIIIIZZ(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJ(com.bytedance.android.gamecp.business.downloadview.DownloadUIView r9, int r10, float r11, int r12, java.lang.String r13, int r14) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.downloadview.DownloadUIView.LJIIJ(com.bytedance.android.gamecp.business.downloadview.DownloadUIView, int, float, int, java.lang.String, int):void");
    }
}
