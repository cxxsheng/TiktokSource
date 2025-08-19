package com.bytedance.android.live.soloktv.floatwindow;

import X.AbstractC660460Pof;
import X.C269880Ab9;
import X.C442650HHg;
import X.C652510Pbq;
import X.C652710PcA;
import X.C653580PdZ;
import X.C656200Phn;
import X.C656260Pht;
import X.C660190PoE;
import X.C660250PoK;
import X.C660290PoO;
import X.C660540Pon;
import X.C660550Poo;
import X.C660580Por;
import X.C660730Pp6;
import X.InterfaceC1162704Zy;
import X.ViewOnTouchListenerC658610Plg;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.soloktv.floatwindow.SaveProgressFloatWindowManager;
import com.bytedance.android.live.soloktv.timeline.SoloKtvTimelineManager;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SoloKtvPublishContentConfig;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.bytedance.ies.videoclip.api.export.ExportCallbackHandlerProxy;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS1002S0100000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS952S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class SaveProgressFloatWindowManager {
    public static final C660290PoO LJIIJ = new C660580Por() { // from class: X.0PoO
        @Override // X.C18567078w, android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C660290PoO c660290PoO = SaveProgressFloatWindowManager.LJIIJ;
            if (C656200Phn.LIZ().LIZJ) {
                C656200Phn.LIZ().LIZLLL(null);
            }
        }

        @Override // X.C18567078w, X.InterfaceC1269100j1N
        public final void LJ(boolean z, boolean z2) {
            C660730Pp6 c660730Pp6;
            C660290PoO c660290PoO = SaveProgressFloatWindowManager.LJIIJ;
            if (C656200Phn.LIZ().LIZJ && (c660730Pp6 = C656200Phn.LIZ().LIZIZ) != null) {
                UtilityKotlinExtentionsKt.LJIJI(c660730Pp6);
            }
        }
    };
    public static final Lazy<SaveProgressFloatWindowManager> LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(101));
    public String LIZ;
    public C660730Pp6 LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public SoloKtvTimelineManager LJ;
    public final ViewOnTouchListenerC658610Plg LJFF = new View.OnTouchListener() { // from class: X.0Plg
        public float a;
        public float b;
        public float c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public ObjectAnimator h;

        {
            int iLIZJ = C1621630sBy.LIZJ(60.0f);
            int iLIZJ2 = C1621630sBy.LIZJ(12.0f) + C1621630sBy.LIZJ(72.0f);
            int iLIZJ3 = C1621630sBy.LIZJ(16.0f) + C1621630sBy.LIZJ(54.0f);
            this.d = C1621630sBy.LJJII() + iLIZJ;
            this.e = C1621630sBy.LJIL() - iLIZJ2;
            this.f = C1621630sBy.LIZJ(16.0f);
            this.g = C1621630sBy.LJJI() - iLIZJ3;
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            if (r1 != 3) goto L9;
         */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean onTouch(android.view.View r7, android.view.MotionEvent r8) {
            /*
                Method dump skipped, instructions count: 243
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.ViewOnTouchListenerC658610Plg.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    };
    public final Function3<Boolean, String, String, Unit> LJI = new ALambdaS1002S0100000_15(this, 4);
    public final Function0<Unit> LJII = new ALambdaS846S0100000_15(this, 208);
    public final Function1<Integer, Unit> LJIIIIZZ = new ALambdaS899S0100000_15(this, 324);
    public final Function2<String, Long, Unit> LJIIIZ = new ALambdaS952S0100000_15(this, 22);

    public final void LIZLLL(Activity activity) {
        LJIIJ.getClass();
        if (this.LIZIZ == null) {
            Application applicationLIZ = C442650HHg.LIZ();
            Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
            C660730Pp6 c660730Pp6 = new C660730Pp6(applicationLIZ);
            this.LIZIZ = c660730Pp6;
            c660730Pp6.LIZJ();
            C660730Pp6 c660730Pp62 = this.LIZIZ;
            if (c660730Pp62 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c660730Pp62, this.LJFF);
            }
            if (activity != null) {
                this.LIZJ = true;
                C656260Pht.LIZ(activity);
            }
        }
        C660730Pp6 c660730Pp63 = this.LIZIZ;
        if (c660730Pp63 != null) {
            UtilityKotlinExtentionsKt.LJIL(c660730Pp63);
        }
    }

    public final void LIZ(final Context context) throws JSONException {
        HSImageView hSImageView;
        HSImageView hSImageView2;
        C660730Pp6 c660730Pp6 = this.LIZIZ;
        if (c660730Pp6 != null) {
            Bitmap bitmapLIZIZ = c660730Pp6.LIZIZ(null);
            if (bitmapLIZIZ != null && (hSImageView2 = c660730Pp6.c) != null) {
                hSImageView2.setImageBitmap(bitmapLIZIZ);
            }
            Bitmap bitmapLIZIZ2 = c660730Pp6.LIZIZ(null);
            if (bitmapLIZIZ2 != null && (hSImageView = c660730Pp6.d) != null) {
                hSImageView.setImageBitmap(bitmapLIZIZ2);
            }
        }
        C660730Pp6 c660730Pp62 = this.LIZIZ;
        if (c660730Pp62 != null) {
            c660730Pp62.setCancelListener(new ALambdaS846S0100000_15(this, 209));
        }
        this.LIZLLL = System.currentTimeMillis();
        SoloKtvTimelineManager soloKtvTimelineManager = this.LJ;
        if (soloKtvTimelineManager != null) {
            ExportCallbackHandlerProxy exportCallbackHandlerProxy = new ExportCallbackHandlerProxy() { // from class: X.0PoG
                @Override // com.ss.bytedance.ies.videoclip.api.export.ExportCallbackHandlerProxy
                public final void onCanceled() throws Resources.NotFoundException {
                    this.LIZ.LIZJ("cancel download", "close", false);
                    UIToastUtil.LIZLLL(UIToastUtil.LIZ, context, R.string.__res_0x7f11af8e, R.drawable.__res_0x7f0871c3);
                }

                @Override // com.ss.bytedance.ies.videoclip.api.export.ExportCallbackHandlerProxy
                public final void onCompleted() throws Resources.NotFoundException {
                    String strLIZIZ = C269880Ab9.LIZIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SaveProgressFloatWindowManager");
                    sb.append(" :");
                    sb.append("export onCompleted");
                    sb.append(", invoke class :");
                    sb.append(C660210PoG.class.getSimpleName());
                    ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
                    SaveProgressFloatWindowManager saveProgressFloatWindowManager = this.LIZ;
                    C660290PoO c660290PoO = SaveProgressFloatWindowManager.LJIIJ;
                    saveProgressFloatWindowManager.LIZJ(null, null, true);
                    UIToastUtil.LIZLLL(UIToastUtil.LIZ, context, R.string.__res_0x7f11af8f, R.drawable.__res_0x7f0871c4);
                }

                @Override // com.ss.bytedance.ies.videoclip.api.export.ExportCallbackHandlerProxy
                public final void onProgress(int i) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("export onProgress： progress=%");
                    sb.append(i);
                    String strRelease = StringBuilderCache.release(sb);
                    String strLIZIZ = C269880Ab9.LIZIZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SaveProgressFloatWindowManager");
                    sb2.append(" :");
                    sb2.append(strRelease);
                    sb2.append(", invoke class :");
                    sb2.append(C660210PoG.class.getSimpleName());
                    ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
                    if (C660190PoE.LIZLLL instanceof C660540Pon) {
                        i = (int) (i * 0.8d);
                    }
                    C660730Pp6 c660730Pp63 = this.LIZ.LIZIZ;
                    if (c660730Pp63 != null) {
                        c660730Pp63.LIZ(i);
                    }
                }

                @Override // com.ss.bytedance.ies.videoclip.api.export.ExportCallbackHandlerProxy
                public final void onFailed(int i, String str, Throwable th) throws Resources.NotFoundException {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("export onFailed: code=");
                    sb.append(i);
                    sb.append(", msg=");
                    sb.append(str);
                    sb.append(", throwable=");
                    sb.append(Log.getStackTraceString(th));
                    String strRelease = StringBuilderCache.release(sb);
                    String strLIZIZ = C269880Ab9.LIZIZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SaveProgressFloatWindowManager");
                    sb2.append(" :");
                    sb2.append(strRelease);
                    sb2.append(", invoke class :");
                    sb2.append(C660210PoG.class.getSimpleName());
                    ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
                    this.LIZ.LIZJ(str, "passive", false);
                    UIToastUtil.LIZLLL(UIToastUtil.LIZ, context, R.string.__res_0x7f11af8e, R.drawable.__res_0x7f0871c3);
                }
            };
            int i = SoloKtvTimelineManager.LJJ;
            soloKtvTimelineManager.LJFF(exportCallbackHandlerProxy, true, null);
        }
    }

    public final void LIZJ(String str, String str2, boolean z) {
        ViewGroup viewGroup;
        MusicPanel value;
        String str3;
        if (!this.LIZJ) {
            return;
        }
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
            if (z) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZLLL;
                HashMap map = new HashMap();
                map.put("from_request_type", value.getFromRequestType());
                C652710PcA.LJJIFFI(value, map);
                map.put("duration", String.valueOf(jCurrentTimeMillis));
                MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_save_duration", map, IRoom.class);
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            HashMap map2 = new HashMap();
            map2.put("from_request_type", value.getFromRequestType());
            C652710PcA.LJJIFFI(value, map2);
            map2.put("save_result", str3);
            if (str == null) {
                str = "";
            }
            map2.put("fail_reason", str);
            if (str2 == null) {
                str2 = "";
            }
            map2.put("fail_type", str2);
            MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_save_result", map2, IRoom.class);
        }
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("releaseFloatWindow");
        sb.append(", invoke class :");
        sb.append(SaveProgressFloatWindowManager.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        SoloKtvTimelineManager soloKtvTimelineManager = this.LJ;
        if (soloKtvTimelineManager != null) {
            soloKtvTimelineManager.LJ();
        }
        this.LIZJ = false;
        C660730Pp6 c660730Pp6 = this.LIZIZ;
        if (c660730Pp6 != null) {
            UtilityKotlinExtentionsKt.LJIJI(c660730Pp6);
        }
        FrameLayout.LayoutParams layoutParams = C656260Pht.LIZ;
        C660730Pp6 c660730Pp62 = C656200Phn.LIZ().LIZIZ;
        if (c660730Pp62 != null && c660730Pp62.getParent() != null) {
            ViewParent parent = c660730Pp62.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c660730Pp62);
            }
        }
        this.LIZIZ = null;
        this.LJ = null;
        this.LIZLLL = 0L;
        this.LIZ = null;
    }

    public final void LIZIZ(final Context context, Bitmap bitmap, AbstractC660460Pof state) throws JSONException {
        MusicPanel value;
        String idString;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IBaseUser currentUser;
        HSImageView hSImageView;
        HSImageView hSImageView2;
        MusicPanel value2;
        String str;
        String string;
        String strLJIJJ;
        Intrinsics.checkNotNullParameter(state, "state");
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        String str2 = "";
        if (interfaceC1162704ZyAl1 != null && (value2 = interfaceC1162704ZyAl1.getValue()) != null) {
            if (state instanceof C660540Pon) {
                str = "publish";
            } else if (!(state instanceof C660550Poo)) {
                str = "";
            } else {
                str = "save_draft";
            }
            String str3 = C652510Pbq.LIZ().l;
            if (str3 == null) {
                str3 = "";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            KtvMusic music = value2.getMusic();
            if (music == null || (string = Long.valueOf(music.LJIILIIL()).toString()) == null) {
                string = "";
            }
            linkedHashMap.put("song_id", string);
            KtvMusic music2 = value2.getMusic();
            if (music2 == null || (strLJIJJ = music2.LJIJJ()) == null) {
                strLJIJJ = "";
            }
            linkedHashMap.put("song_name", strLJIJJ);
            linkedHashMap.put("enter_from", str3);
            linkedHashMap.put("button_type", str);
            C652710PcA.LJJII(linkedHashMap);
            MiddlewareLiveLogger.inst().sendLog("livesdk_solo_enter_video_edit_page_click", linkedHashMap, new Object[0]);
        }
        C660730Pp6 c660730Pp6 = this.LIZIZ;
        if (c660730Pp6 != null) {
            Bitmap bitmapLIZIZ = c660730Pp6.LIZIZ(bitmap);
            if (bitmapLIZIZ != null && (hSImageView2 = c660730Pp6.c) != null) {
                hSImageView2.setImageBitmap(bitmapLIZIZ);
            }
            Bitmap bitmapLIZIZ2 = c660730Pp6.LIZIZ(bitmap);
            if (bitmapLIZIZ2 != null && (hSImageView = c660730Pp6.d) != null) {
                hSImageView.setImageBitmap(bitmapLIZIZ2);
            }
        }
        C660730Pp6 c660730Pp62 = this.LIZIZ;
        if (c660730Pp62 != null) {
            c660730Pp62.setCancelListener(new ALambdaS846S0100000_15(this, 210));
        }
        this.LIZLLL = System.currentTimeMillis();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl12 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl12 != null && (value = interfaceC1162704ZyAl12.getValue()) != null) {
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUser = iMiddlewareUserCenterUser.getCurrentUser()) == null || (idString = currentUser.getIdString()) == null) {
                idString = "";
            }
            String strLJIIJ = value.getMusic().LJIIJ();
            if (strLJIIJ == null) {
                strLJIIJ = "";
            }
            String strValueOf = String.valueOf(value.getMusic().getId());
            String strLJIJJ2 = value.getMusic().LJIJJ();
            if (strLJIJJ2 != null) {
                str2 = strLJIJJ2;
            }
            C660250PoK c660250PoK = new C660250PoK(strLJIIJ, strValueOf, str2, idString);
            List<SoloKtvPublishContentConfig> list = C660190PoE.LIZ;
            SoloKtvTimelineManager soloKtvTimelineManager = this.LJ;
            final Function3<Boolean, String, String, Unit> releaseFloatWindowCB = this.LJI;
            final Function1<Integer, Unit> updateProgressCB = this.LJIIIIZZ;
            Function2<String, Long, Unit> publishOrSaveDraftCB = this.LJIIIZ;
            Intrinsics.checkNotNullParameter(releaseFloatWindowCB, "releaseFloatWindowCB");
            Intrinsics.checkNotNullParameter(updateProgressCB, "updateProgressCB");
            Intrinsics.checkNotNullParameter(publishOrSaveDraftCB, "publishOrSaveDraftCB");
            C660190PoE.LJ = c660250PoK;
            C660190PoE.LIZLLL = state;
            if (soloKtvTimelineManager != null) {
                soloKtvTimelineManager.LJFF(new ExportCallbackHandlerProxy() { // from class: X.0PoF
                    @Override // com.ss.bytedance.ies.videoclip.api.export.ExportCallbackHandlerProxy
                    public final void onCanceled() {
                        releaseFloatWindowCB.invoke(Boolean.FALSE, "cancel download", "close");
                        AbstractC660460Pof abstractC660460Pof = C660190PoE.LIZLLL;
                        if (abstractC660460Pof instanceof C660540Pon) {
                            UIToastUtil.showTextToast$default(UIToastUtil.LIZ, context, R.string.__res_0x7f11afa6, 0, false, false, 28, (Object) null);
                        } else {
                            if (!(abstractC660460Pof instanceof C660550Poo)) {
                                return;
                            }
                            UIToastUtil.showTextToast$default(UIToastUtil.LIZ, context, R.string.__res_0x7f11afab, 0, false, false, 28, (Object) null);
                        }
                    }

                    @Override // com.ss.bytedance.ies.videoclip.api.export.ExportCallbackHandlerProxy
                    public final void onCompleted() {
                        String strLIZIZ = C269880Ab9.LIZIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("VideoPublishUtil");
                        sb.append(" :");
                        sb.append("export onCompleted");
                        sb.append(", invoke class :");
                        sb.append(C660200PoF.class.getSimpleName());
                        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
                    }

                    @Override // com.ss.bytedance.ies.videoclip.api.export.ExportCallbackHandlerProxy
                    public final void onProgress(int i) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("export onProgress： progress=%");
                        sb.append(i);
                        String strRelease = StringBuilderCache.release(sb);
                        String strLIZIZ = C269880Ab9.LIZIZ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("VideoPublishUtil");
                        sb2.append(" :");
                        sb2.append(strRelease);
                        sb2.append(", invoke class :");
                        sb2.append(C660200PoF.class.getSimpleName());
                        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
                        if (C660190PoE.LIZLLL instanceof C660540Pon) {
                            i = (int) (i * 0.8d);
                        }
                        updateProgressCB.invoke(Integer.valueOf(i));
                    }

                    @Override // com.ss.bytedance.ies.videoclip.api.export.ExportCallbackHandlerProxy
                    public final void onFailed(int i, String str4, Throwable th) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("export onFailed: code=");
                        sb.append(i);
                        sb.append(", msg=");
                        sb.append(str4);
                        sb.append(", throwable=");
                        sb.append(Log.getStackTraceString(th));
                        String strRelease = StringBuilderCache.release(sb);
                        String strLIZIZ = C269880Ab9.LIZIZ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("VideoPublishUtil");
                        sb2.append(" :");
                        sb2.append(strRelease);
                        sb2.append(", invoke class :");
                        sb2.append(C660200PoF.class.getSimpleName());
                        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
                        releaseFloatWindowCB.invoke(Boolean.FALSE, str4, "passive");
                        AbstractC660460Pof abstractC660460Pof = C660190PoE.LIZLLL;
                        if (abstractC660460Pof instanceof C660540Pon) {
                            UIToastUtil.showTextToast$default(UIToastUtil.LIZ, context, R.string.__res_0x7f11afa6, 0, false, false, 28, (Object) null);
                        } else {
                            if (!(abstractC660460Pof instanceof C660550Poo)) {
                                return;
                            }
                            UIToastUtil.showTextToast$default(UIToastUtil.LIZ, context, R.string.__res_0x7f11afab, 0, false, false, 28, (Object) null);
                        }
                    }
                }, false, publishOrSaveDraftCB);
            }
        }
    }
}
