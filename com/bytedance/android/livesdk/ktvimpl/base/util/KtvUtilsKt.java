package com.bytedance.android.livesdk.ktvimpl.base.util;

import X.C05F3;
import X.C0C07;
import X.C0C62;
import X.C0PWP;
import X.C0PWW;
import X.C1295704vQ;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C2562509uG;
import X.C268680AYd;
import X.C297850BfA;
import X.C309360Bxj;
import X.C310600Bzj;
import X.C312290C5w;
import X.C650330PWa;
import X.C652010Pb2;
import X.C945080aal;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702406ep;
import X.InterfaceC312270C5u;
import X.InterfaceC918970Zue;
import Y.ACListenerS239S0200000_3;
import Y.AConsumerS102S0100000_15;
import Y.ADListenerS427S0200000_15;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.PermissionType;
import com.bytedance.android.livesdk.message.model.RTChorusOperateType;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS225S0300000_2;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes8.dex */
public final class KtvUtilsKt {
    public static final boolean LJ() {
        return ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin();
    }

    public static final boolean LJI() {
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        if (currentScene != 4 && currentScene != 5 && currentScene != 8 && currentScene != 9 && currentScene != 12 && currentScene != 16) {
            return false;
        }
        return true;
    }

    public static final boolean LJII() {
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        C0C62 c0c62LJFF = C309360Bxj.LJFF();
        if (c0c62LJFF == null || (interfaceC1702406epLJJ = c0c62LJFF.LJJ()) == null || (value = interfaceC1702406epLJJ.getValue()) == null || (c312290C5wLJJIII = value.LJJIII()) == null || c312290C5wLJJIII.LIZ != 9) {
            return false;
        }
        return true;
    }

    public static final boolean LJFF() {
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        C0C62 c0c62LJFF;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value2;
        C312290C5w c312290C5wLJJIII2;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ2 = C309360Bxj.LJFF().LJJ();
        if (interfaceC1702406epLJJ2 != null && (value = interfaceC1702406epLJJ2.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null && c312290C5wLJJIII.LIZ == 9 && (c0c62LJFF = C309360Bxj.LJFF()) != null && (interfaceC1702406epLJJ = c0c62LJFF.LJJ()) != null && (value2 = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII2 = value2.LJJIII()) != null && c312290C5wLJJIII2.LIZIZ == 61) {
            return true;
        }
        return false;
    }

    public static final String LIZLLL(MusicPanel musicPanel) {
        long jLJIILIIL;
        KtvMusic music;
        if (musicPanel != null && (music = musicPanel.getMusic()) != null) {
            jLJIILIIL = music.LJIILIIL();
        } else {
            jLJIILIIL = 0;
        }
        return String.valueOf(jLJIILIIL);
    }

    public static final boolean LJIIIIZZ(MusicPanel musicPanel) {
        if (musicPanel == null || !com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJJIIZI(musicPanel) || com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJIIZILJ(musicPanel)) {
            return false;
        }
        return true;
    }

    public static final void LJIIIZ(View view, IImageModel iImageModel) {
        if (view != null && iImageModel != null) {
            Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(iImageModel);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            ((InterfaceC918970Zue) observableLJIIJ.compose(new C945080aal()).as(C1634230sWI.LIZJ(view))).LIZJ(new AConsumerS102S0100000_15((Function1) new ALambdaS887S0100000_3(view, 812), 211), new AConsumerS102S0100000_15((Function1) AFLambdaS356S0000000_4.get$arr$(100), 211));
        }
    }

    public static final void LJIIL(boolean z, boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateKtvAllStateValue ");
        sb.append(z);
        sb.append(" ;; ");
        sb.append(z2);
        sb.append(' ');
        ALogger.i("KtvUtils", StringBuilderCache.release(sb));
        if (z) {
            KtvContext.L1.getClass();
            C0PWP.LJIIJJI(1);
            C0PWP.LIZ(8);
        } else {
            KtvContext.L1.getClass();
            C0PWP.LJIIJJI(8);
        }
        if (z2) {
            KtvContext.L1.getClass();
            C0PWP.LJIIJJI(1);
            C0PWP.LJIIJJI(8);
            C0PWP.LIZ(32);
            return;
        }
        KtvContext.L1.getClass();
        C0PWP.LJIIJJI(32);
    }

    public static final boolean LIZ(MusicPanel musicPanel, boolean z) {
        boolean z2;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<Boolean> mutableLiveData;
        if (!z ? !(musicPanel == null || !com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJJIJIIJI(musicPanel)) : !(musicPanel == null || !com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJJIJIIJIL(musicPanel))) {
            z2 = true;
        } else {
            z2 = false;
            if (musicPanel != null) {
            }
            return z2;
        }
        if (com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJJIJ(musicPanel)) {
            if (C310600Bzj.LIZJ()) {
                Integer numLIZ = C0C07.LJIIIZ.LIZ();
                if (numLIZ == null || numLIZ.intValue() != 1 || !z2) {
                    return false;
                }
                return true;
            }
            KtvContext.L1.getClass();
            if (C0PWP.LJIIIZ()) {
                if (C310600Bzj.LIZ()) {
                    Integer numLIZ2 = C0C07.LJIIIIZZ.LIZ();
                    if (numLIZ2 == null || numLIZ2.intValue() != 1 || !z2) {
                        return false;
                    }
                } else {
                    Integer numLIZ3 = C0C07.LJII.LIZ();
                    if (numLIZ3 == null || numLIZ3.intValue() != 1 || !z2) {
                        return false;
                    }
                }
            } else {
                C650330PWa.n.getClass();
                C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
                if (c650330PWaLIZ == null || (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) == null || (value = interfaceC1162704ZyEl1.getValue()) == null || (mutableLiveData = value.o) == null || !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) || !z2) {
                    return false;
                }
            }
            return true;
        }
        return z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0016 A[PHI: r9
      0x0016: PHI (r9v1 com.bytedance.android.livesdkapi.roomplayer.LivePlayerView) = 
      (r9v0 com.bytedance.android.livesdkapi.roomplayer.LivePlayerView)
      (r9v4 com.bytedance.android.livesdkapi.roomplayer.LivePlayerView)
     binds: [B:3:0x0006, B:9:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.graphics.Bitmap] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.graphics.Bitmap LIZJ(android.content.Context r7, com.bytedance.android.livesdkapi.view.IRenderView r8, com.bytedance.android.livesdkapi.roomplayer.LivePlayerView r9) {
        /*
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            r4 = 0
            if (r9 != 0) goto L16
            if (r8 == 0) goto L44
            android.view.ViewParent r9 = r8.getParent()
        Le:
            boolean r0 = r9 instanceof com.bytedance.android.livesdkapi.roomplayer.LivePlayerView
            if (r0 == 0) goto L1c
            com.bytedance.android.livesdkapi.roomplayer.LivePlayerView r9 = (com.bytedance.android.livesdkapi.roomplayer.LivePlayerView) r9
            if (r9 == 0) goto L1c
        L16:
            android.graphics.Bitmap r0 = r9.getPreSceneRenderBitmap()
            if (r0 != 0) goto L29
        L1c:
            boolean r0 = r8 instanceof android.view.TextureView
            if (r0 == 0) goto L42
            r0 = r8
            android.view.TextureView r0 = (android.view.TextureView) r0
            if (r0 == 0) goto L42
            android.graphics.Bitmap r0 = r0.getBitmap()
        L29:
            r5.element = r0
            if (r0 == 0) goto L46
            int r0 = r0.getWidth()
            if (r0 <= 0) goto L46
            T r0 = r5.element
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            int r0 = r0.getHeight()
            if (r0 <= 0) goto L46
            T r0 = r5.element
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            return r0
        L42:
            r0 = r4
            goto L29
        L44:
            r9 = r4
            goto Le
        L46:
            if (r8 == 0) goto L9a
            android.view.View r6 = r8.getSelfView()
        L4c:
            boolean r0 = r6 instanceof com.bytedance.android.livesdkapi.view.TextureRenderView
            if (r0 == 0) goto L86
            android.view.TextureView r6 = (android.view.TextureView) r6
            if (r6 == 0) goto L86
            boolean r0 = r6.isAvailable()
            if (r0 == 0) goto L86
            int r0 = r6.getWidth()
            if (r0 <= 0) goto L86
            int r0 = r6.getHeight()
            if (r0 <= 0) goto L86
            if (r7 == 0) goto L8b
            android.content.res.Resources r0 = r7.getResources()
            android.util.DisplayMetrics r3 = r0.getDisplayMetrics()
            int r2 = r6.getWidth()
            int r1 = r6.getHeight()
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.RGB_565
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r3, r2, r1, r0)
        L7e:
            if (r0 == 0) goto L84
            android.graphics.Bitmap r4 = r6.getBitmap(r0)
        L84:
            r5.element = r4
        L86:
            T r0 = r5.element
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            return r0
        L8b:
            int r2 = r6.getWidth()
            int r1 = r6.getHeight()
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.RGB_565
            android.graphics.Bitmap r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r2, r1, r0)
            goto L7e
        L9a:
            r6 = r4
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt.LIZJ(android.content.Context, com.bytedance.android.livesdkapi.view.IRenderView, com.bytedance.android.livesdkapi.roomplayer.LivePlayerView):android.graphics.Bitmap");
    }

    public static void LJIIJ(Context context, String content, Function0 function0, Function0 confirmFunc) {
        String cancelText = C1621630sBy.LJJIII(R.string.__res_0x7f11921e);
        String confirmText = C1621630sBy.LJJIII(R.string.__res_0x7f119414);
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(cancelText, "cancelText");
        Intrinsics.checkNotNullParameter(confirmText, "confirmText");
        Intrinsics.checkNotNullParameter(confirmFunc, "confirmFunc");
        if (context == null) {
            C652010Pb2.LIZIZ("openDialog error,context is null");
            return;
        }
        Activity activityLIZ = C1295704vQ.LIZ(context);
        if (activityLIZ != null && !activityLIZ.isFinishing()) {
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            LiveDialog.Builder builder = new LiveDialog.Builder(activityLIZ, 4);
            C297850BfA c297850BfA = builder.LIZ;
            c297850BfA.LJIIJ = true;
            c297850BfA.LJIIJJI = true;
            c297850BfA.LIZLLL = content;
            builder.LIZJ(0, confirmText, new ACListenerS239S0200000_3(booleanRef, confirmFunc, 7));
            builder.LIZ.LJIIIIZZ = new ADListenerS427S0200000_15(booleanRef, function0, 2);
            builder.LIZJ(1, cancelText, new ACListenerS239S0200000_3(booleanRef, function0, 8));
            builder.LJII();
            return;
        }
        C652010Pb2.LIZIZ("openDialog error,activity is null or isFinishing");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, android.app.Dialog, com.bytedance.android.livesdk.widget.LiveDialog] */
    public static final void LJIIJJI(RTChorusOperateType operateType, Integer num, C2562509uG c2562509uG, Function0<Unit> cancelCallback, Function0<Unit> confirmCallback) {
        Activity topActivity;
        TextView textView;
        TextView textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView3;
        HSImageView hSImageView;
        TextView textView4;
        TextView textView5;
        Long l;
        String str;
        String str2;
        long jLongValue;
        Long l2;
        Long l3;
        String str3;
        String str4;
        long jLongValue2;
        Long l4;
        Intrinsics.checkNotNullParameter(operateType, "operateType");
        Intrinsics.checkNotNullParameter(cancelCallback, "cancelCallback");
        Intrinsics.checkNotNullParameter(confirmCallback, "confirmCallback");
        IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
        if (iMiddlewareHostApp != null && (topActivity = iMiddlewareHostApp.getTopActivity()) != null) {
            TextView textView6 = null;
            View viewInflate = LayoutInflater.from(topActivity).inflate(R.layout.__res_0x7f0d3db6, (ViewGroup) null);
            if (viewInflate != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title);
                textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.content);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c_b);
                textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.yyg);
                hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j0g);
                textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j1u);
                textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hp3);
                textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cancel_btn);
            } else {
                textView = null;
                textView2 = null;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                textView3 = null;
                hSImageView = null;
                textView4 = null;
                textView5 = null;
            }
            long jLongValue3 = 0;
            String str5 = "";
            if (operateType == RTChorusOperateType.JOIN_CHORUS) {
                int value = PermissionType.FansClub.getValue();
                if (num != null && num.intValue() == value) {
                    if (textView != null) {
                        UtilityKotlinExtentionsKt.LJIJI(textView);
                    }
                    UIUtils.updateLayoutMargin(viewInflate, -3, C1621630sBy.LIZJ(4.0f), -3, -3);
                    if (textView2 != null) {
                        textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119e88));
                    }
                    if (textView3 != null) {
                        textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119e8a));
                    }
                    if (hSImageView != null) {
                        UtilityKotlinExtentionsKt.LJIJI(hSImageView);
                    }
                    if (textView4 != null) {
                        UtilityKotlinExtentionsKt.LJIJI(textView4);
                    }
                    if (textView5 != null) {
                        UtilityKotlinExtentionsKt.LJIJI(textView5);
                    }
                    if (textView6 != null) {
                        textView6.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11921e));
                    }
                } else {
                    int value2 = PermissionType.Subscribe.getValue();
                    if (num != null && num.intValue() == value2) {
                        if (textView != null) {
                            UtilityKotlinExtentionsKt.LJIJI(textView);
                        }
                        UIUtils.updateLayoutMargin(viewInflate, -3, C1621630sBy.LIZJ(4.0f), -3, -3);
                        if (textView2 != null) {
                            textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119e8b));
                        }
                        if (textView3 != null) {
                            textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119e8f));
                        }
                        if (hSImageView != null) {
                            UtilityKotlinExtentionsKt.LJIJI(hSImageView);
                        }
                        if (textView4 != null) {
                            UtilityKotlinExtentionsKt.LJIJI(textView4);
                        }
                        if (textView5 != null) {
                            UtilityKotlinExtentionsKt.LJIJI(textView5);
                        }
                        if (textView6 != null) {
                            textView6.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11921e));
                        }
                    } else {
                        int value3 = PermissionType.SendAssignGift.getValue();
                        if (num != null && num.intValue() == value3) {
                            if (textView != null) {
                                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119f04));
                            }
                            if (textView2 != null) {
                                Object[] objArr = new Object[3];
                                if (c2562509uG == null || (str4 = c2562509uG.d) == null) {
                                    str4 = "";
                                }
                                objArr[0] = str4;
                                if (c2562509uG != null && (l4 = c2562509uG.e) != null) {
                                    jLongValue2 = l4.longValue();
                                } else {
                                    jLongValue2 = 0;
                                }
                                objArr[1] = Long.valueOf(jLongValue2);
                                objArr[2] = LiveCoinConfigUtils.INSTANCE.getCurrencyDesc();
                                textView2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119efc, objArr));
                            }
                            if (textView3 != null) {
                                textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119f02));
                            }
                            if (c2562509uG != null && (str3 = c2562509uG.f) != null) {
                                str5 = str3;
                            }
                            LiveImageUtils.LJIILL(hSImageView, ImageModel.genBy(str5), ImageView.ScaleType.FIT_XY);
                            if (textView4 != null) {
                                Object[] objArr2 = new Object[2];
                                if (c2562509uG != null && (l3 = c2562509uG.e) != null) {
                                    jLongValue3 = l3.longValue();
                                }
                                objArr2[0] = Long.valueOf(jLongValue3);
                                objArr2[1] = LiveCoinConfigUtils.INSTANCE.getCurrencyDesc();
                                textView4.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119f00, objArr2));
                            }
                            if (textView5 != null) {
                                textView5.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119efe));
                            }
                            if (textView6 != null) {
                                textView6.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11921e));
                            }
                        }
                    }
                }
            } else if (operateType == RTChorusOperateType.ORDER_SONG) {
                int value4 = PermissionType.FansClub.getValue();
                if (num != null && num.intValue() == value4) {
                    if (textView != null) {
                        UtilityKotlinExtentionsKt.LJIJI(textView);
                    }
                    UIUtils.updateLayoutMargin(viewInflate, -3, C1621630sBy.LIZJ(4.0f), -3, -3);
                    if (textView2 != null) {
                        textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119e89));
                    }
                    if (textView3 != null) {
                        textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119e8a));
                    }
                    if (hSImageView != null) {
                        UtilityKotlinExtentionsKt.LJIJI(hSImageView);
                    }
                    if (textView4 != null) {
                        UtilityKotlinExtentionsKt.LJIJI(textView4);
                    }
                    if (textView5 != null) {
                        UtilityKotlinExtentionsKt.LJIJI(textView5);
                    }
                    if (textView6 != null) {
                        textView6.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11921e));
                    }
                } else {
                    int value5 = PermissionType.Subscribe.getValue();
                    if (num != null && num.intValue() == value5) {
                        if (textView != null) {
                            UtilityKotlinExtentionsKt.LJIJI(textView);
                        }
                        UIUtils.updateLayoutMargin(viewInflate, -3, C1621630sBy.LIZJ(4.0f), -3, -3);
                        if (textView2 != null) {
                            textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119e8c));
                        }
                        if (textView3 != null) {
                            textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119e8f));
                        }
                        if (hSImageView != null) {
                            UtilityKotlinExtentionsKt.LJIJI(hSImageView);
                        }
                        if (textView4 != null) {
                            UtilityKotlinExtentionsKt.LJIJI(textView4);
                        }
                        if (textView5 != null) {
                            UtilityKotlinExtentionsKt.LJIJI(textView5);
                        }
                        if (textView6 != null) {
                            textView6.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11921e));
                        }
                    } else {
                        int value6 = PermissionType.SendAssignGift.getValue();
                        if (num != null && num.intValue() == value6) {
                            if (textView != null) {
                                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119f05));
                            }
                            if (textView2 != null) {
                                Object[] objArr3 = new Object[3];
                                if (c2562509uG == null || (str2 = c2562509uG.d) == null) {
                                    str2 = "";
                                }
                                objArr3[0] = str2;
                                if (c2562509uG != null && (l2 = c2562509uG.e) != null) {
                                    jLongValue = l2.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                objArr3[1] = Long.valueOf(jLongValue);
                                objArr3[2] = LiveCoinConfigUtils.INSTANCE.getCurrencyDesc();
                                textView2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119efd, objArr3));
                            }
                            if (textView3 != null) {
                                textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119f03));
                            }
                            if (c2562509uG != null && (str = c2562509uG.f) != null) {
                                str5 = str;
                            }
                            LiveImageUtils.LJIILL(hSImageView, ImageModel.genBy(str5), ImageView.ScaleType.FIT_XY);
                            if (textView4 != null) {
                                Object[] objArr4 = new Object[2];
                                if (c2562509uG != null && (l = c2562509uG.e) != null) {
                                    jLongValue3 = l.longValue();
                                }
                                objArr4[0] = Long.valueOf(jLongValue3);
                                objArr4[1] = LiveCoinConfigUtils.INSTANCE.getCurrencyDesc();
                                textView4.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119f01, objArr4));
                            }
                            if (textView5 != null) {
                                textView5.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119eff));
                            }
                            if (textView6 != null) {
                                textView6.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11921e));
                            }
                        }
                    }
                }
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, C05F3.LIZ(500L, new ALambdaS225S0300000_2(booleanRef, (Ref.BooleanRef) confirmCallback, (Function0<Unit>) objectRef, (Ref.ObjectRef<Dialog>) 0)));
            }
            if (textView6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, C05F3.LIZ(500L, new ALambdaS225S0300000_2(booleanRef, (Ref.BooleanRef) cancelCallback, (Function0<Unit>) objectRef, (Ref.ObjectRef<Dialog>) 1)));
            }
            LiveDialog.Builder builder = new LiveDialog.Builder(topActivity, 0);
            builder.LIZ.LJ = viewInflate;
            ?? LIZ = builder.LIZ();
            objectRef.element = LIZ;
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(LIZ, new ADListenerS427S0200000_15(booleanRef, cancelCallback, 1));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show((Dialog) objectRef.element);
        }
    }
}
