package com.bytedance.android.live.broadcast.audio;

import X.AbstractC670100QAb;
import X.C0C4A;
import X.C0C4E;
import X.C0Q7G;
import X.C0QAI;
import X.C0QAJ;
import X.C0QAO;
import X.C0QAT;
import X.C1637570sbg;
import X.C21248617yr;
import X.C309360Bxj;
import X.C671380QEz;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC670150QAg;
import X.InterfaceC670450QBk;
import Y.AConsumerS102S0100000_15;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.broadcast.api.VoiceLiveThemeApi;
import com.bytedance.android.live.broadcast.audio.VoiceLiveThemeManager;
import com.bytedance.android.live.broadcast.dialog.theme.VoiceLiveThemeManageDialog;
import com.bytedance.android.live.broadcast.theme.IMiddlewareVoiceLiveThemeManager$CC;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.FileUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.config.LIVE_LOCAL_DEFAULT_THEME_RES;
import com.bytedance.android.livesdk.jsbridge.methods.draft.SerializeUtilKt;
import com.bytedance.android.livesdk.model.LiveAudioBgConfig;
import com.bytedance.android.livesdk.radio.VideoThemeDownloadManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IAnimatedBgInfo;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IThemeShowArea;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveThemeKt;
import com.bytedance.android.livesdkapi.depend.model.live.audio.UploadBackgroundResponse;
import com.bytedance.android.uicomponent.loading.UIProgressDialog;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS111S0101000_6;
import kotlin.jvm.internal.ALambdaS119S0101000_15;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS4S0201100_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes8.dex */
public final class VoiceLiveThemeManager extends AbstractC670100QAb implements C0Q7G {
    public static final VoiceLiveThemeManager LJIIL = new VoiceLiveThemeManager();
    public int LIZJ;
    public final C0C4A LIZLLL = new C0C4A();
    public UIProgressDialog LJ;
    public final TransmitHandler LJFF;
    public Disposable LJI;
    public WeakReference<C0QAJ> LJII;
    public String[] LJIIIIZZ;
    public String[] LJIIIZ;
    public final CompositeDisposable LJIIJ;
    public final C0QAT LJIIJJI;

    @Override // X.C0Q7B
    public final int LJ() {
        return this.LIZJ;
    }

    @Override // X.C0Q7B
    public final String[] LJIIJJI() {
        return (String[]) this.LJIIIZ.clone();
    }

    @Override // X.C0Q7B
    public final String[] LJIILLIIL() {
        return (String[]) this.LJIIIIZZ.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0QAT] */
    public VoiceLiveThemeManager() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VoiceLiveThemeManager_<init>_mMainHandler");
        this.LJFF = transmitHandler;
        this.LJIIIIZZ = new String[0];
        this.LJIIIZ = new String[0];
        new HashMap();
        this.LJIIJ = new CompositeDisposable();
        this.LJIIJJI = new InterfaceC670150QAg() { // from class: X.0QAT
            @Override // X.InterfaceC670150QAg
            public final void onProgress(final long j, final long j2) {
                final VoiceLiveThemeManager voiceLiveThemeManager = this.LIZ;
                voiceLiveThemeManager.LJFF.post(new Runnable() { // from class: X.0QAV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        UIProgressDialog uIProgressDialog;
                        UIProgressDialog uIProgressDialog2;
                        UIProgressDialog uIProgressDialog3 = voiceLiveThemeManager.LJ;
                        if (uIProgressDialog3 == null) {
                            return;
                        }
                        if (!uIProgressDialog3.isShowing() && (uIProgressDialog2 = voiceLiveThemeManager.LJ) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(uIProgressDialog2);
                        }
                        int i = (int) ((j * 100) / (j2 + 10));
                        UIProgressDialog uIProgressDialog4 = voiceLiveThemeManager.LJ;
                        Intrinsics.checkNotNull(uIProgressDialog4);
                        if (i > uIProgressDialog4.getProgress() && (uIProgressDialog = voiceLiveThemeManager.LJ) != null) {
                            uIProgressDialog.setProgress(i);
                        }
                    }
                });
            }
        };
    }

    @Override // X.C0Q7G
    public final void LIZIZ() {
        String strSubstring = VideoThemeDownloadManager.LIZIZ().substring(0, r2.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        File file = new File(strSubstring);
        if (file.exists() && file.canWrite()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    @Override // X.C0QAZ, X.C0Q7B
    public final void LJII(int i) {
        VoiceLiveThemeManageDialog.Companion.getClass();
        if (VoiceLiveThemeManageDialog.isShowing) {
            IMiddlewareVoiceLiveThemeManager$CC.requestThemeList$default(this, i, null, 2, null);
        }
    }

    @Override // X.C0Q7G
    public final IVoiceLiveTheme LJI(int i) {
        return this.LIZLLL.LIZ(i).LIZIZ().getValue();
    }

    @Override // X.C0Q7B
    public final IVoiceLiveTheme LJIIIZ(int i) {
        return this.LIZLLL.LIZ(i).LIZ().getValue();
    }

    public final ArrayList<IVoiceLiveTheme> LJIJ(int i) {
        ArrayList<IVoiceLiveTheme> value = this.LIZLLL.LIZ(i).LIZJ().getValue();
        if (value == null) {
            return new ArrayList<>();
        }
        return value;
    }

    public static void LJJI(String str) {
        File file = new File(str);
        if (file.exists() && file.canWrite() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
            return;
        }
        File file2 = new File(VideoThemeDownloadManager.LIZJ(str));
        if (file2.exists() && file2.canWrite()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
        }
    }

    public final IVoiceLiveTheme LJIJI(int i) {
        IVoiceLiveTheme next;
        Iterator<IVoiceLiveTheme> it = LJIJ(i).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getImageUri(), LIVE_LOCAL_DEFAULT_THEME_RES.INSTANCE.getValue().LIZ)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        IVoiceLiveTheme iVoiceLiveTheme = next;
        if (iVoiceLiveTheme == null) {
            IVoiceLiveTheme iVoiceLiveThemeDefaultVoiceLiveTheme = LiveAudioBgConfig.defaultVoiceLiveTheme();
            Intrinsics.checkNotNullExpressionValue(iVoiceLiveThemeDefaultVoiceLiveTheme, "defaultVoiceLiveTheme(...)");
            return iVoiceLiveThemeDefaultVoiceLiveTheme;
        }
        return iVoiceLiveTheme;
    }

    public final boolean LJIL(int i) {
        Integer value = this.LIZLLL.LIZ(i).LIZLLL().getValue();
        if (value == null) {
            return false;
        }
        int iIntValue = value.intValue();
        if ((iIntValue != 1 && iIntValue != 2) || i == 3) {
            return false;
        }
        return true;
    }

    @Override // X.C0Q7B
    public final void LJIILL(final int i) {
        final long roomId;
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        if (currentRoom != null) {
            roomId = currentRoom.getRoomId();
        } else {
            roomId = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestOneKeyBroadcastThemeList.type:");
        sb.append(i);
        sb.append(",roomId:");
        sb.append(roomId);
        ALogger.i("[VideoTalk]VoiceLiveThemeManager", StringBuilderCache.release(sb));
        Observable<C941030aUE<C0QAO>> observableFetchOneKeyVoiceLiveThemeList = ((VoiceLiveThemeApi) LiveClient.get().getService(VoiceLiveThemeApi.class)).fetchOneKeyVoiceLiveThemeList(i, roomId, 4);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableFetchOneKeyVoiceLiveThemeList.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new Function1<C941030aUE<C0QAO>, Unit>() { // from class: com.bytedance.android.live.broadcast.audio.VoiceLiveThemeManager$requestOneKeyBroadcastThemeList$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C941030aUE<C0QAO> c941030aUE) {
                List<IVoiceLiveTheme> list;
                C941030aUE<C0QAO> c941030aUE2 = c941030aUE;
                C0QAO c0qao = c941030aUE2.data;
                if (c0qao != null) {
                    list = c0qao.LIZ;
                } else {
                    list = null;
                }
                if (list != null && !list.isEmpty()) {
                    C0QAO c0qao2 = c941030aUE2.data;
                    if (c0qao2 != null) {
                        int i2 = i;
                        long j = roomId;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("requestThemeList.success.bgType:");
                        sb2.append(i2);
                        sb2.append(",roomId:");
                        sb2.append(j);
                        sb2.append(",preChoice:");
                        sb2.append(c0qao2.LIZJ);
                        sb2.append(",ugc:");
                        sb2.append(c0qao2.LIZIZ);
                        sb2.append(",imgType:");
                        sb2.append(c0qao2.LJ);
                        sb2.append(",animType:");
                        sb2.append(c0qao2.LIZLLL);
                        sb2.append(",list:");
                        sb2.append(c0qao2.LIZ);
                        ALogger.i("[VideoTalk]VoiceLiveThemeManager", StringBuilderCache.release(sb2));
                    }
                    VoiceLiveThemeManager voiceLiveThemeManager = this.this$0;
                    C0QAO data = c941030aUE2.data;
                    Intrinsics.checkNotNullExpressionValue(data, "data");
                    voiceLiveThemeManager.LJJII(data, i);
                    C671380QEz.LIZLLL(null, true);
                } else {
                    ALogger.e("VoiceLiveTheme", "theme list is empty");
                    C671380QEz.LIZLLL(new Exception("theme list is empty"), false);
                }
                return Unit.INSTANCE;
            }
        }, 5), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(6), 5));
    }

    public final boolean LJIJJLI(File file) {
        if (file == null || !file.exists()) {
            return false;
        }
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String name2 = file.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        String strSubstring = name.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) name2, ".", 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String[] strArr = this.LJIIIIZZ;
        if (strArr.length == 0) {
            return false;
        }
        for (String str : strArr) {
            if (Intrinsics.areEqual(str, strSubstring)) {
                return true;
            }
        }
        return false;
    }

    public final boolean LJJ(File file) {
        if (file == null || !file.exists()) {
            return false;
        }
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String name2 = file.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        String strSubstring = name.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) name2, ".", 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String[] strArr = this.LJIIIZ;
        if (strArr.length == 0) {
            return false;
        }
        for (String str : strArr) {
            if (Intrinsics.areEqual(str, strSubstring)) {
                return true;
            }
        }
        return false;
    }

    public final void LJJIFFI(int i) {
        IVoiceLiveTheme next;
        NextLiveData<ArrayList<IVoiceLiveTheme>> nextLiveDataLIZJ = this.LIZLLL.LIZ(i).LIZJ();
        ArrayList<IVoiceLiveTheme> value = nextLiveDataLIZJ.getValue();
        if (value != null && !value.isEmpty()) {
            Iterator<IVoiceLiveTheme> it = value.iterator();
            while (true) {
                next = null;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
                IVoiceLiveTheme iVoiceLiveTheme = next;
                if (!iVoiceLiveTheme.isUgcImage() && !IVoiceLiveThemeKt.isAddImage(iVoiceLiveTheme)) {
                    break;
                }
            }
            IVoiceLiveTheme iVoiceLiveThemeLJIJI = next;
            if (iVoiceLiveThemeLJIJI == null) {
                iVoiceLiveThemeLJIJI = LJIJI(5);
            }
            Iterator<IVoiceLiveTheme> it2 = value.iterator();
            while (it2.hasNext()) {
                IVoiceLiveTheme next2 = it2.next();
                if (next2.isUgcImage()) {
                    if (next2 != null) {
                        value.remove(next2);
                        LIZJ(iVoiceLiveThemeLJIJI, i);
                        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
                        if (currentRoom != null) {
                            long roomId = currentRoom.getRoomId();
                            if (roomId != 0) {
                                LJIIIIZZ(roomId, iVoiceLiveThemeLJIJI, i);
                            }
                        }
                        nextLiveDataLIZJ.setValue(value);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // X.C0Q7G
    public final void LIZLLL(Observer<ArrayList<IVoiceLiveTheme>> observer, int i) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZLLL.LIZ(i).LIZJ().removeObserver(observer);
    }

    @Override // X.C0Q7B
    public final void LJFF(Observer<IVoiceLiveTheme> observer, int i) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZLLL.LIZ(i).LIZ().removeObserver(observer);
    }

    @Override // X.C0Q7B
    public final void LJIILJJIL(int i, Function2<? super List<? extends IVoiceLiveTheme>, ? super Boolean, Unit> function2) {
        long roomId;
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        if (currentRoom != null) {
            roomId = currentRoom.getRoomId();
        } else {
            roomId = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestThemeList.type:");
        sb.append(i);
        sb.append(",roomId:");
        sb.append(roomId);
        ALogger.i("[VideoTalk]VoiceLiveThemeManager", StringBuilderCache.release(sb));
        Observable<C941030aUE<C0QAO>> observableFetchVoiceLiveThemeList = ((VoiceLiveThemeApi) LiveClient.get().getService(VoiceLiveThemeApi.class)).fetchVoiceLiveThemeList(i, roomId);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableFetchVoiceLiveThemeList.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS4S0201100_15(this, (VoiceLiveThemeManager) i, (int) function2, (Function2<? super List<? extends IVoiceLiveTheme>, ? super Boolean, Unit>) roomId, 0L), 5), new AConsumerS102S0100000_15((Function1) new ALambdaS119S0101000_15(i, (int) function2, (Function2<? super List<? extends IVoiceLiveTheme>, ? super Boolean, Unit>) 1), 5));
    }

    @Override // X.C0Q7B
    public final void LIZJ(IVoiceLiveTheme theme, int i) {
        String uri;
        IVoiceLiveTheme next;
        IImageModel animatedBg;
        Intrinsics.checkNotNullParameter(theme, "theme");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateCurrentTheme.bgType:");
        sb.append(i);
        sb.append(",theme:");
        sb.append(theme);
        ALogger.i("[VideoTalk]VoiceLiveThemeManager", StringBuilderCache.release(sb));
        C0C4E c0c4eLIZ = this.LIZLLL.LIZ(i);
        c0c4eLIZ.LIZIZ().setValue(c0c4eLIZ.LIZ().getValue());
        c0c4eLIZ.LIZ().setValue(theme);
        if (theme.isUgcImage()) {
            ArrayList<IVoiceLiveTheme> value = c0c4eLIZ.LIZJ().getValue();
            if (value == null) {
                value = new ArrayList<>();
            }
            Iterator<IVoiceLiveTheme> it = value.iterator();
            while (true) {
                uri = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next.isUgcImage()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            IVoiceLiveTheme iVoiceLiveTheme = next;
            if (iVoiceLiveTheme != null) {
                int iIndexOf = value.indexOf(iVoiceLiveTheme);
                if (!IVoiceLiveThemeKt.isSourceEqual(iVoiceLiveTheme, theme)) {
                    value.set(iIndexOf, theme);
                    IAnimatedBgInfo animatedBgInfo = iVoiceLiveTheme.getAnimatedBgInfo();
                    if (animatedBgInfo != null && (animatedBg = animatedBgInfo.getAnimatedBg()) != null) {
                        uri = animatedBg.getUri();
                    }
                    LJJI(String.valueOf(uri));
                    c0c4eLIZ.LIZJ().setValue(value);
                    return;
                }
                return;
            }
            value.add(0, theme);
            c0c4eLIZ.LIZJ().setValue(value);
        }
    }

    @Override // X.C0Q7B
    public final void LJIIZILJ(final int i, final Function2 function2) {
        final long roomId;
        int i2;
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        if (currentRoom != null) {
            roomId = currentRoom.getRoomId();
        } else {
            roomId = 0;
        }
        if (i == 100) {
            i2 = 1;
        } else {
            i2 = i;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestThemeList ;; realBgType == ");
        sb.append(i2);
        sb.append(" ;; bgType == ");
        sb.append(i);
        sb.append(" ;; imageType == ");
        sb.append(5);
        sb.append(" ;; roomId == ");
        sb.append(roomId);
        sb.append(" ;; playMode == ");
        sb.append(36L);
        ALogger.i("[VideoTalk]VoiceLiveThemeManager", StringBuilderCache.release(sb));
        final long j = 36;
        Observable<C941030aUE<C0QAO>> observableFetchVoiceLiveThemeList = ((VoiceLiveThemeApi) LiveClient.get().getService(VoiceLiveThemeApi.class)).fetchVoiceLiveThemeList(i2, roomId, String.valueOf(5), 36L);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        final int i3 = 5;
        RxUtilKt.LIZIZ(observableFetchVoiceLiveThemeList.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new Function1<C941030aUE<C0QAO>, Unit>() { // from class: com.bytedance.android.live.broadcast.audio.VoiceLiveThemeManager$requestThemeList$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C941030aUE<C0QAO> c941030aUE) {
                List<IVoiceLiveTheme> list;
                List<IVoiceLiveTheme> list2;
                C941030aUE<C0QAO> c941030aUE2 = c941030aUE;
                C0QAO c0qao = c941030aUE2.data;
                if (c0qao != null) {
                    list = c0qao.LIZ;
                } else {
                    list = null;
                }
                if (list != null && !list.isEmpty()) {
                    C0QAO c0qao2 = c941030aUE2.data;
                    if (c0qao2 != null) {
                        int i4 = i3;
                        long j2 = j;
                        int i5 = i;
                        long j3 = roomId;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("requestThemeList.success;; imageType == ");
                        sb2.append(i4);
                        sb2.append(" ;; playMode == ");
                        sb2.append(j2);
                        sb2.append(" ;; bgType:");
                        sb2.append(i5);
                        sb2.append(",roomId:");
                        sb2.append(j3);
                        sb2.append(",preChoice:");
                        sb2.append(c0qao2.LIZJ);
                        sb2.append(",ugc:");
                        sb2.append(c0qao2.LIZIZ);
                        sb2.append(",imgType:");
                        sb2.append(c0qao2.LJ);
                        sb2.append(",animType:");
                        sb2.append(c0qao2.LIZLLL);
                        sb2.append(",list:");
                        sb2.append(c0qao2.LIZ);
                        ALogger.i("[VideoTalk]VoiceLiveThemeManager", StringBuilderCache.release(sb2));
                        if (i5 == 100 && j2 == 36 && i4 == 5 && (list2 = c0qao2.LIZ) != null) {
                            Iterator<T> it = list2.iterator();
                            while (it.hasNext()) {
                                ((IVoiceLiveTheme) it.next()).setBgType(100);
                            }
                        }
                    }
                    VoiceLiveThemeManager voiceLiveThemeManager = this.this$0;
                    C0QAO data = c941030aUE2.data;
                    Intrinsics.checkNotNullExpressionValue(data, "data");
                    voiceLiveThemeManager.LJJII(data, i);
                    Function2<List<? extends IVoiceLiveTheme>, Boolean, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(c941030aUE2.data.LIZ, Boolean.TRUE);
                    }
                    C671380QEz.LIZLLL(null, true);
                } else {
                    ALogger.e("VoiceLiveTheme", "theme list is empty");
                    C671380QEz.LIZLLL(new Exception("theme list is empty"), false);
                }
                return Unit.INSTANCE;
            }
        }, 5), new AConsumerS102S0100000_15((Function1) new ALambdaS119S0101000_15(function2, (Function2<? super List<? extends IVoiceLiveTheme>, ? super Boolean, Unit>) i, 2), 5)), this.LJIIJ);
    }

    public final void LJIJJ(long j, IVoiceLiveTheme theme) {
        String imageUri;
        Intrinsics.checkNotNullParameter(theme, "theme");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteTheme.room:");
        sb.append(j);
        sb.append(",theme:");
        sb.append(theme);
        ALogger.i("[VideoTalk]VoiceLiveThemeManager", StringBuilderCache.release(sb));
        if (IVoiceLiveThemeKt.isLocalUgcTheme(theme)) {
            LJJIFFI(theme.getBgType());
            return;
        }
        if (theme.getAnimatedBgInfo() != null) {
            IAnimatedBgInfo animatedBgInfo = theme.getAnimatedBgInfo();
            Intrinsics.checkNotNull(animatedBgInfo);
            IImageModel animatedBg = animatedBgInfo.getAnimatedBg();
            if (animatedBg != null) {
                imageUri = animatedBg.getUri();
            } else {
                return;
            }
        } else {
            imageUri = theme.getImageUri();
        }
        if (imageUri != null && imageUri.length() != 0) {
            Observable<C941030aUE<Object>> observableDeleteTheme = ((VoiceLiveThemeApi) LiveClient.get().getService(VoiceLiveThemeApi.class)).deleteTheme(j, theme.getImageUri(), theme.getBgType());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            observableDeleteTheme.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(this, theme, 2), 5), new AConsumerS102S0100000_15((Function1) AFLambdaS358S0000000_6.get$arr$(9), 5));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00cb A[PHI: r6
      0x00cb: PHI (r6v4 com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme) = 
      (r6v3 com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme)
      (r6v7 com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme)
     binds: [B:38:0x00c9, B:53:0x0107] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(X.C0QAO r10, int r11) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.audio.VoiceLiveThemeManager.LJJII(X.0QAO, int):void");
    }

    @Override // X.C0Q7B
    public final void LIZ(int i, LifecycleOwner lifecycleOwner, Observer observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZLLL.LIZ(i).LIZJ().observe(lifecycleOwner, observer, true);
    }

    @Override // X.C0Q7B
    public final void LJIILIIL(int i, LifecycleOwner lifecycleOwner, Observer observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZLLL.LIZ(i).LIZ().observe(lifecycleOwner, observer, true);
    }

    @Override // X.C0Q7B
    public final void LJIIIIZZ(long j, IVoiceLiveTheme theme, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(theme, "theme");
        if (j <= 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selectTheme.room:");
        sb.append(j);
        sb.append(",bgType:");
        sb.append(i);
        sb.append(",theme:");
        sb.append(theme);
        ALogger.i("[VideoTalk]VoiceLiveThemeManager", StringBuilderCache.release(sb));
        this.LIZJ = i;
        if (i == 100) {
            i2 = 1;
        } else {
            i2 = i;
        }
        Observable<C941030aUE<Object>> observableSelectTheme = ((VoiceLiveThemeApi) LiveClient.get().getService(VoiceLiveThemeApi.class)).selectTheme(j, theme.getImageUri(), theme.getImageType(), i2);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableSelectTheme.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS35S0100100_6(j, theme, 0), 5), new AConsumerS102S0100000_15((Function1) new ALambdaS111S0101000_6(this, i, 1), 5));
    }

    @Override // X.C0Q7G
    public final void LJIIJ(long j, String imageUri, String fileFormat, IThemeShowArea iThemeShowArea, int i) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        Intrinsics.checkNotNullParameter(fileFormat, "fileFormat");
        if (iThemeShowArea != null) {
            strValueOf = String.valueOf(SerializeUtilKt.toJson(iThemeShowArea));
        } else {
            strValueOf = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addUgcBgTheme.roomId:");
        sb.append(j);
        sb.append(",image:");
        sb.append(imageUri);
        sb.append(",format:");
        sb.append(fileFormat);
        sb.append(",bgType:");
        sb.append(i);
        ALogger.i("[VideoTalk]VoiceLiveThemeManager", StringBuilderCache.release(sb));
        Observable<C941030aUE<UploadBackgroundResponse>> observableAddUgcBgTheme = ((VoiceLiveThemeApi) LiveClient.get().getService(VoiceLiveThemeApi.class)).addUgcBgTheme(j, imageUri, fileFormat, strValueOf, i);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LJIIJ.add(observableAddUgcBgTheme.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS119S0101000_15(this, i, 0), 5), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(5), 5)));
    }

    @Override // X.C0Q7G
    public final void LJIIL(FragmentActivity fragmentActivity, final long j, final String path, final IThemeShowArea iThemeShowArea, final int i, C0QAJ c0qaj) {
        final boolean z = true;
        Intrinsics.checkNotNullParameter(path, "path");
        final File file = new File(path);
        if (!file.exists()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b13e);
            if (c0qaj != null) {
                c0qaj.t0();
                return;
            }
            return;
        }
        if (LJJ(file) && FileUtils.getFileSize(file) > 20971520) {
            ToastUtil.centerToast(R.string.__res_0x7f1194f8);
            if (c0qaj != null) {
                c0qaj.t0();
                return;
            }
            return;
        }
        if (LJIJJLI(file) && FileUtils.getFileSize(file) > 20971520) {
            ToastUtil.centerToast(R.string.__res_0x7f1194f3);
            if (c0qaj != null) {
                c0qaj.t0();
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uploadFile.bgType");
        sb.append(i);
        sb.append(",roomId:");
        sb.append(j);
        sb.append(",path");
        sb.append(path);
        ALogger.d("[VideoTalk]VoiceLiveThemeManager", StringBuilderCache.release(sb));
        if (fragmentActivity != null) {
            UIProgressDialog uIProgressDialog = new UIProgressDialog(fragmentActivity);
            uIProgressDialog.setMessage(uIProgressDialog.getContext().getResources().getString(R.string.__res_0x7f1194f6));
            uIProgressDialog.setCancelable(false);
            uIProgressDialog.setCloseViewVisible(true);
            uIProgressDialog.setCLoseViewAlpha(0.5f);
            uIProgressDialog.setProgressStyle(0);
            uIProgressDialog.setOnCloseListener(new InterfaceC670450QBk() { // from class: X.0QAR
                @Override // X.InterfaceC670450QBk
                public final void onClose() {
                    C0QAJ c0qaj2;
                    WeakReference<C0QAJ> weakReference = this.LIZ.LJII;
                    if (weakReference != null && (c0qaj2 = weakReference.get()) != null) {
                        c0qaj2.t0();
                    }
                    Disposable disposable = this.LIZ.LJI;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                }
            });
            this.LJ = uIProgressDialog;
        }
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String name2 = file.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        final String strSubstring = name.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) name2, ".", 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        final C0QAT c0qat = this.LJIIJJI;
        TypedOutput typedOutput = new TypedOutput(c0qat, file) { // from class: X.0QAh
            public final WeakReference<InterfaceC670150QAg> LIZ;
            public long LIZIZ;
            public long LIZJ;
            public final File LIZLLL;
            public final String LJ = "multipart/form-data";

            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public final String md5Stub() {
                return null;
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput, com.bytedance.retrofit2.mime.TypedInput
            public final String mimeType() {
                return this.LJ;
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public final String fileName() {
                return this.LIZLLL.getName();
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public final long length() {
                return this.LIZLLL.length();
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public final void writeTo(OutputStream outputStream) throws IOException {
                byte[] bArr = new byte[1024];
                FileInputStream fileInputStream = new FileInputStream(this.LIZLLL);
                this.LIZJ = length();
                this.LIZIZ = 0L;
                while (true) {
                    try {
                        int i2 = fileInputStream.read(bArr);
                        if (i2 != -1) {
                            outputStream.write(bArr, 0, i2);
                            this.LIZIZ += i2;
                            InterfaceC670150QAg interfaceC670150QAg = this.LIZ.get();
                            if (interfaceC670150QAg != null) {
                                interfaceC670150QAg.onProgress(this.LIZIZ, this.LIZJ);
                            }
                        } else {
                            return;
                        }
                    } finally {
                        fileInputStream.close();
                    }
                }
            }

            {
                this.LIZ = new WeakReference<>(c0qat);
                this.LIZLLL = file;
            }
        };
        MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
        multipartTypedOutput.addPart("data", typedOutput);
        this.LJII = new WeakReference<>(c0qaj);
        Observable<C941030aUE<C0QAI>> observableUploadFile = ((VoiceLiveThemeApi) LiveClient.get().getService(VoiceLiveThemeApi.class)).uploadFile("audio_room_bg", multipartTypedOutput);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LJI = observableUploadFile.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new Function1<C941030aUE<C0QAI>, Unit>() { // from class: com.bytedance.android.live.broadcast.audio.VoiceLiveThemeManager$uploadFile$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C941030aUE<C0QAI> c941030aUE) {
                C0QAJ c0qaj2;
                String str = c941030aUE.data.LIZ;
                if (str != null) {
                    VoiceLiveThemeManager voiceLiveThemeManager = this.this$0;
                    boolean z2 = z;
                    File file2 = file;
                    IThemeShowArea iThemeShowArea2 = iThemeShowArea;
                    int i2 = i;
                    long j2 = j;
                    String str2 = strSubstring;
                    String str3 = path;
                    UIProgressDialog uIProgressDialog2 = voiceLiveThemeManager.LJ;
                    if (uIProgressDialog2 != null && uIProgressDialog2.isShowing()) {
                        UIProgressDialog uIProgressDialog3 = voiceLiveThemeManager.LJ;
                        if (uIProgressDialog3 != null) {
                            uIProgressDialog3.dismiss();
                        }
                        voiceLiveThemeManager.LJ = null;
                    }
                    ToastUtil.centerToast(R.string.__res_0x7f1194f5);
                    if (z2) {
                        IVoiceLiveTheme iVoiceLiveTheme = (IVoiceLiveTheme) C21248617yr.LIZLLL(IVoiceLiveTheme.class);
                        iVoiceLiveTheme.setLocalPath(str3);
                        iVoiceLiveTheme.setImageType(1);
                        iVoiceLiveTheme.setBgStatus(1);
                        iVoiceLiveTheme.setImageUri(str);
                        if (voiceLiveThemeManager.LJJ(file2)) {
                            IAnimatedBgInfo iAnimatedBgInfo = (IAnimatedBgInfo) C21248617yr.LIZLLL(IAnimatedBgInfo.class);
                            iAnimatedBgInfo.setThemeShowArea(iThemeShowArea2);
                            String name3 = file2.getName();
                            Intrinsics.checkNotNull(name3);
                            String strSubstring2 = name3.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) name3, ".", 0, false, 6, (Object) null));
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            iAnimatedBgInfo.setFileFormat(strSubstring2);
                            IImageModel iImageModel = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
                            iImageModel.setUri(str);
                            iAnimatedBgInfo.setAnimatedBg(iImageModel);
                            iVoiceLiveTheme.setAnimatedBgInfo(iAnimatedBgInfo);
                            iVoiceLiveTheme.setFormatType(2);
                        }
                        if (voiceLiveThemeManager.LJIJJLI(file2)) {
                            iVoiceLiveTheme.setFormatType(1);
                        }
                        iVoiceLiveTheme.setBgType(i2);
                        voiceLiveThemeManager.LIZJ(iVoiceLiveTheme, i2);
                    }
                    WeakReference<C0QAJ> weakReference = voiceLiveThemeManager.LJII;
                    if (weakReference != null && (c0qaj2 = weakReference.get()) != null) {
                        c0qaj2.LIZ();
                    }
                    if (j2 != 0) {
                        voiceLiveThemeManager.LJIIJ(j2, str, str2, iThemeShowArea2, i2);
                    }
                }
                ALogger.d("[VideoTalk]VoiceLiveThemeManager", "uploadFile success");
                return Unit.INSTANCE;
            }
        }, 5), new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(fragmentActivity, this, 3), 5));
    }
}
