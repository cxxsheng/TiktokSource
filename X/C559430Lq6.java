package X;

import Y.ACListenerS26S0200000_13;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.image.BaseImageManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.widget.IMCommonDetailBottomView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherImgInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0Lq6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559430Lq6 extends IMCommonDetailBottomView implements InterfaceC1732010v40 {
    public static final /* synthetic */ int w = 0;
    public InterfaceC559370Lq0 s;

    /* renamed from: t, reason: collision with root package name */
    public C557350Lmk f1658t;
    public AppCompatTextView u;
    public PopupToast v;

    @Override // X.InterfaceC1732010v40
    public final Fragment LIZ() {
        return null;
    }

    @Override // X.InterfaceC1732010v40
    public final FeedParam LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC1732010v40
    public final void LIZLLL() {
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIIZ() {
        this.s = null;
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJJ(int i, float f, int i2) {
    }

    @Override // X.InterfaceC1732010v40
    public final Aweme LJ() {
        return LJJIIJZLJL();
    }

    @Override // X.InterfaceC1732010v40
    public final Aweme LIZJ() {
        InterfaceC559370Lq0 interfaceC559370Lq0 = this.s;
        if (interfaceC559370Lq0 == null) {
            return null;
        }
        return interfaceC559370Lq0.LLILIL();
    }

    public final Aweme LJJIIJZLJL() {
        Aweme awemeB2;
        InterfaceC559370Lq0 interfaceC559370Lq0 = this.s;
        if (interfaceC559370Lq0 == null || (awemeB2 = interfaceC559370Lq0.b2()) == null) {
            return new Aweme();
        }
        return awemeB2;
    }

    public final void LJJIIJ() {
        PopupToast popupToast = this.v;
        if (popupToast != null) {
            try {
                if (popupToast.LIZLLL.isShowing()) {
                    popupToast.LIZLLL.dismiss();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.rep5.fas16.imv2", "disloa", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.widget.IMCommonDetailBottomView
    public final void LJJIFFI() {
        Message messageLIZJ = C575280MaZ.LIZJ(LJJIIJZLJL(), false);
        if (messageLIZJ != null) {
            if (messageLIZJ.getMsgType() != 141 && messageLIZJ.getMsgType() != 153) {
                AppCompatTextView appCompatTextView = this.u;
                if (appCompatTextView != null) {
                    TimonTransmit.android_view_View_post(appCompatTextView, new Runnable() { // from class: X.0Lq4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AppCompatTextView appCompatTextView2 = this.a.u;
                            if (appCompatTextView2 != null) {
                                appCompatTextView2.setText(PlatformAbility.LIZIZ.getBrand().getString(R.string.__res_0x7f1146b2, (Map<String, String>) null));
                            }
                            AppCompatTextView appCompatTextView3 = this.a.u;
                            if (appCompatTextView3 != null) {
                                appCompatTextView3.requestLayout();
                            }
                        }
                    });
                }
            } else {
                AppCompatTextView appCompatTextView2 = this.u;
                if (appCompatTextView2 != null) {
                    TimonTransmit.android_view_View_post(appCompatTextView2, new Runnable() { // from class: X.0Lq5
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String string;
                            AppCompatTextView appCompatTextView3 = this.a.u;
                            if (appCompatTextView3 != null) {
                                Context context = appCompatTextView3.getContext();
                                if (context != null) {
                                    string = context.getString(R.string.__res_0x7f114b8c);
                                } else {
                                    string = null;
                                }
                                appCompatTextView3.setText(string);
                            }
                            AppCompatTextView appCompatTextView4 = this.a.u;
                            if (appCompatTextView4 != null) {
                                appCompatTextView4.requestLayout();
                            }
                        }
                    });
                }
                C557350Lmk c557350Lmk = this.f1658t;
                if (c557350Lmk != null) {
                    c557350Lmk.LIZIZ();
                }
            }
            String conversationId = messageLIZJ.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            String str = C1848800y6N.LIZ;
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("conversation_id", conversationId);
            C1866710yZG.LJFF("fast_shoot_show", c1849320y7D.builder());
        }
    }

    @Override // X.AbstractC550510Lbi
    public final void LJII(View view) {
        if (view != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4h8_res_0x7f0ac5f3);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            this.u = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u6__res_0x7f0a8abe);
            new C0MXZ().LJIIJ(LJIILJJIL());
            View viewLJIILJJIL = LJIILJJIL();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJIILJJIL, new ACListenerS26S0200000_13(this, viewLJIILJJIL, 54));
        }
        Message messageLIZJ = C575280MaZ.LIZJ(LJJIIJZLJL(), false);
        if (messageLIZJ != null && (messageLIZJ.getMsgType() == 141 || messageLIZJ.getMsgType() == 153)) {
            return;
        }
        C557350Lmk c557350Lmk = new C557350Lmk();
        this.f1658t = c557350Lmk;
        c557350Lmk.LIZJ();
    }

    public final void LJJIIZI(Message message) {
        List<ShootTogetherImgInfo> mixedImages;
        PopupToast popupToast = this.v;
        if (popupToast != null) {
            popupToast.dismiss();
        }
        final ShootTogetherContent shootTogetherContent = null;
        this.v = DuxToast.showDoubleBallLoadingToast(this.q.getContext(), null);
        BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true);
        if (baseContentLJLIL instanceof ShootTogetherContent) {
            shootTogetherContent = (ShootTogetherContent) baseContentLJLIL;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (shootTogetherContent != null && (mixedImages = shootTogetherContent.getMixedImages()) != null) {
            Iterator<T> it = mixedImages.iterator();
            while (it.hasNext()) {
                C2226908hE c2226908hELIZ = C2227308hI.LIZ(EncryptUrlModel.convert(((ShootTogetherImgInfo) it.next()).getUrl()));
                linkedHashMap.put(c2226908hELIZ.LIZIZ.get(0), c2226908hELIZ);
            }
        }
        final Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        final int size = linkedHashMap.size();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShootTogetherPhotoSize: ");
        sb.append(size);
        ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb));
        final ArrayList arrayList = new ArrayList();
        for (final Map.Entry entry : linkedHashMap.entrySet()) {
            final boolean zUserFrescoImPrivateCache = C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache();
            final boolean zUserFrescoImEncryptCache = C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache();
            String strLJIL = ImFrescoHelper.LJIL(applicationContext, (String) entry.getKey(), zUserFrescoImPrivateCache, zUserFrescoImEncryptCache);
            if ((!StringsKt__StringsKt.isBlank(strLJIL)) && C1900090zR6.LIZ(strLJIL)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ShootTogetherPhotoLocalPath: ");
                sb2.append(strLJIL);
                sb2.append(" : ");
                sb2.append((String) entry.getKey());
                ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb2));
                LJJIIZ(size, strLJIL, arrayList, shootTogetherContent);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ShootTogetherPhotoRemoteUrl: ");
                sb3.append((String) entry.getKey());
                ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb3));
                LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load(entry.getValue());
                lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.with(applicationContext);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_callerId(lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load, "shoot_together");
                lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.LJJIJ = CacheChoice.CUSTOM;
                if (zUserFrescoImPrivateCache) {
                    lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.LJJJJI = "im_private_fresco_cache";
                } else if (zUserFrescoImEncryptCache) {
                    lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.LJJJJI = "im_encrypt_fresco_cache";
                } else {
                    lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.LJJIJ = CacheChoice.DEFAULT;
                }
                lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.loadBitmap(new DummyImageLoadListener() { // from class: X.0LqA
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                        String message2;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("ShootTogetherOnFailed: ");
                        sb4.append(arrayList.size());
                        sb4.append(" : ");
                        if (th != null) {
                            message2 = th.getMessage();
                        } else {
                            message2 = null;
                        }
                        sb4.append(message2);
                        ShootTogetherHelper.LJIILL(StringBuilderCache.release(sb4));
                        this.LJJIIJ();
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        boolean z;
                        String strLJIL2 = ImFrescoHelper.LJIL(applicationContext, entry.getKey(), zUserFrescoImPrivateCache, zUserFrescoImEncryptCache);
                        if (strLJIL2.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z && C1900090zR6.LIZ(strLJIL2)) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("ShootTogetherOnCompleted 1: ");
                            sb4.append(arrayList.size());
                            sb4.append(" : ");
                            sb4.append(strLJIL2);
                            ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb4));
                            this.LJJIIZ(size, strLJIL2, arrayList, shootTogetherContent);
                            return;
                        }
                        if (bitmap != null && !bitmap.isRecycled()) {
                            String path = new File(new BaseImageManager(applicationContext).getTmpDir(), String.valueOf(System.currentTimeMillis())).getPath();
                            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("ShootTogetherOnCompleted 2: ");
                            sb5.append(arrayList.size());
                            sb5.append(" : ");
                            sb5.append(path);
                            ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb5));
                            C1745420vPd.LIZJ(100, path, bitmap);
                            this.LJJIIZ(size, path, arrayList, shootTogetherContent);
                            return;
                        }
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("ShootTogetherOnCompleted error: ");
                        sb6.append(arrayList.size());
                        sb6.append(" : ");
                        sb6.append(entry.getKey());
                        ShootTogetherHelper.LJIILL(StringBuilderCache.release(sb6));
                        this.LJJIIJ();
                    }
                });
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C559430Lq6(View mView, C0LMC c0lmc) {
        super(mView);
        Intrinsics.checkNotNullParameter(mView, "mView");
        this.s = c0lmc;
    }

    public final void LJJIIZ(int i, String str, List<String> list, ShootTogetherContent shootTogetherContent) {
        list.add(str);
        if (list.size() == i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startShootTogetherPost: ");
            sb.append(list.size());
            ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb));
            LJJIIJ();
            Context context = this.q.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Activity activityLIZ = ContextExtKt.LIZ(context);
            Intrinsics.checkNotNull(activityLIZ);
            C0MG8.LIZ(activityLIZ, list, shootTogetherContent);
        }
    }
}
