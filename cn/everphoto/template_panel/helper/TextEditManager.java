package cn.everphoto.template_panel.helper;

import X.C1113650eye;
import X.C1113820eyv;
import X.C1378210lrM;
import X.C1378250lrQ;
import X.C1378270lrS;
import X.C973010bJo;
import X.InterfaceC1097720eYx;
import X.InterfaceC1378060lr7;
import X.InterfaceC1378230lrO;
import X.InterfaceC1378410lrg;
import X.InterfaceC1378420lrh;
import Y.ACListenerS66S0100000_29;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import cn.everphohto.template_base.textedit.controller.PlayerTextEditController;
import cn.everphohto.template_base.textedit.view.PlayerTextEditExtraView;
import cn.everphohto.template_base.textedit.view.PlayerTextEditView;
import cn.everphoto.template_panel.helper.TextEditManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.ies.cutsameconsumer.templatemodel.TextSegment;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.cut_ui.TextItem;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class TextEditManager {
    public final FragmentActivity LIZ;
    public final ViewGroup LIZIZ;
    public final InterfaceC1097720eYx LIZJ;
    public final PlayerTextEditController LIZLLL;
    public Function2<? super String, ? super String, Unit> LJ;
    public Function0<Unit> LJFF;

    public final List<String> LIZ() {
        PlayerTextEditController playerTextEditController = this.LIZLLL;
        List<C1113820eyv> list = playerTextEditController.LJIIL;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            List<C1113820eyv> list2 = playerTextEditController.LJIIL;
            Intrinsics.checkNotNull(list2);
            for (C1113820eyv c1113820eyv : list2) {
                if (c1113820eyv.LIZLLL != null) {
                    String str = c1113820eyv.LIZJ;
                    Intrinsics.checkNotNull(str);
                    arrayList.add(str);
                }
            }
            return arrayList;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [X.0lrZ] */
    public final void LIZIZ(List<? extends TextSegment> list) {
        int[] canvasSize;
        ArrayList arrayList;
        int[] canvasSize2;
        int[] canvasSize3;
        Intrinsics.checkNotNullParameter(list, "list");
        final PlayerTextEditController playerTextEditController = this.LIZLLL;
        playerTextEditController.LJIIZILJ = AFLambdaS387S0000000_29.get$arr$(1);
        FragmentActivity activity = this.LIZ;
        ViewGroup contentView = this.LIZIZ;
        C1378270lrS c1378270lrS = new C1378270lrS() { // from class: X.0lrN
            @Override // X.C1378270lrS, X.InterfaceC1378230lrO
            public final void LIZIZ() {
                this.LIZ.LIZJ.pause();
            }

            @Override // X.C1378270lrS, X.InterfaceC1378230lrO
            public final boolean LJIIIIZZ() {
                if (this.LIZ.LIZJ.isPlaying()) {
                    this.LIZ.LIZJ.pause();
                    return false;
                }
                this.LIZ.LIZJ.play();
                return true;
            }

            @Override // X.C1378270lrS, X.InterfaceC1378230lrO
            public final int[] getCanvasSize() {
                int i = this.LIZ.LIZJ.LJIIZILJ()[0];
                int i2 = this.LIZ.LIZJ.LJIIZILJ()[1];
                int i3 = C1378300lrV.LIZIZ;
                int i4 = C1378300lrV.LIZ;
                float f = i3;
                float f2 = i4;
                float f3 = i / i2;
                int[] iArr = new int[2];
                if (f / f2 > f3) {
                    iArr[1] = i4;
                    iArr[0] = (int) (f2 * f3);
                    return iArr;
                }
                iArr[0] = i3;
                iArr[1] = (int) (f / f3);
                return iArr;
            }

            @Override // X.C1378270lrS, X.InterfaceC1378230lrO
            public final C1378280lrT LJ(C1113820eyv c1113820eyv) {
                if (TextUtils.isEmpty(c1113820eyv.LIZIZ)) {
                    return null;
                }
                RectF rectF = new RectF();
                InterfaceC1097720eYx interfaceC1097720eYx = this.LIZ.LIZJ;
                Intrinsics.checkNotNull(c1113820eyv);
                String str = c1113820eyv.LIZIZ;
                Intrinsics.checkNotNull(str);
                interfaceC1097720eYx.LIZIZ(str, rectF);
                float f = c1113820eyv.LJ;
                C1378280lrT c1378280lrT = new C1378280lrT();
                c1378280lrT.LJIIIZ = f;
                float f2 = rectF.right;
                float f3 = rectF.left;
                c1378280lrT.LJIIJ = f2 - f3;
                float f4 = rectF.bottom;
                float f5 = rectF.top;
                c1378280lrT.LJIIJJI = f4 - f5;
                c1378280lrT.LJIIL = f3;
                c1378280lrT.LJIILIIL = f5;
                return c1378280lrT;
            }

            @Override // X.C1378270lrS, X.InterfaceC1378230lrO
            public final void LIZLLL(C1113820eyv c1113820eyv, String str) {
                String str2;
                Function2<? super String, ? super String, Unit> function2;
                if (c1113820eyv != null && str != null && (str2 = c1113820eyv.LIZIZ) != null && (function2 = this.LIZ.LJ) != null) {
                    function2.invoke(str2, str);
                }
            }

            @Override // X.C1378270lrS, X.InterfaceC1378230lrO
            public final void LJI(String str, boolean z) {
                if ((!TextUtils.isEmpty(str)) && str != null) {
                    this.LIZ.LIZJ.LJI(str, z);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v3, types: [X.0eXR] */
            @Override // X.C1378270lrS, X.InterfaceC1378230lrO
            public final void LJIIJJI(C1113820eyv c1113820eyv, int i, final Function1<? super Integer, Unit> function1) {
                if (c1113820eyv == null) {
                    return;
                }
                Long lValueOf = Long.valueOf(c1113820eyv.LJFF);
                if (lValueOf.longValue() >= 0) {
                    this.LIZ.LIZJ.LJIL((int) lValueOf.longValue(), false, new InterfaceC1096810eXU() { // from class: X.0eXR
                        @Override // X.InterfaceC1096810eXU
                        public final void LIZ(int i2) {
                            Function1<Integer, Unit> function12 = function1;
                            if (function12 != null) {
                                function12.invoke(Integer.valueOf(i2));
                            }
                        }
                    });
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v2, types: [X.0lrY] */
            @Override // X.C1378270lrS, X.InterfaceC1378230lrO
            public final void LJIIJ(int[] iArr, int i, int i2, final C973020bJp c973020bJp) {
                if (iArr != null && iArr.length != 0) {
                    final TextEditManager textEditManager = this.LIZ;
                    textEditManager.LIZJ.LJIJJ(iArr, i, i2, new InterfaceC1096800eXT() { // from class: X.0lrY
                        @Override // X.InterfaceC1096800eXT
                        public final void LIZ(byte[] bArr, int i3, int i4, int i5) {
                            if (bArr != null) {
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i4, i5, Bitmap.Config.ARGB_8888);
                                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
                                InterfaceC973030bJq interfaceC973030bJq = c973020bJp;
                                if (interfaceC973030bJq != null) {
                                    interfaceC973030bJq.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, String.valueOf(i3));
                                    return;
                                }
                                return;
                            }
                            textEditManager.LIZJ.LJIILL();
                            InterfaceC973030bJq interfaceC973030bJq2 = c973020bJp;
                            if (interfaceC973030bJq2 == null) {
                                return;
                            }
                            interfaceC973030bJq2.LIZ(null, "");
                        }
                    });
                } else {
                    c973020bJp.LIZ(null, "");
                }
            }
        };
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        playerTextEditController.LIZLLL = activity;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.tku);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        playerTextEditController.LIZ = (PlayerTextEditView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._4bf_res_0x7f0ac4e3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        playerTextEditController.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.vv7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        playerTextEditController.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        PlayerTextEditView playerTextEditView = playerTextEditController.LIZ;
        C1378210lrM c1378210lrM = null;
        if (playerTextEditView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
            playerTextEditView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(playerTextEditView, new View.OnClickListener() { // from class: X.04k3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1225204k3.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1225204k3 viewOnClickListenerC1225204k3, View view) {
                String simpleName;
                viewOnClickListenerC1225204k3.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1225204k3.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
                    }
                } catch (Exception unused) {
                }
            }
        });
        final C1378250lrQ c1378250lrQ = playerTextEditController.LJIILJJIL;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.th__res_0x7f0a806a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        final PlayerTextEditExtraView playerTextEditExtraView = (PlayerTextEditExtraView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        c1378250lrQ.getClass();
        Intrinsics.checkNotNullParameter(playerTextEditExtraView, "playerTextEditExtraView");
        c1378250lrQ.LIZ = playerTextEditExtraView;
        playerTextEditExtraView.setPlayerExtraListener(new InterfaceC1378420lrh() { // from class: X.0lrR
            @Override // X.InterfaceC1378420lrh
            public final void LIZIZ() {
                playerTextEditExtraView.LIZIZ(false, c1378250lrQ.LIZIZ);
                C1378250lrQ c1378250lrQ2 = c1378250lrQ;
                C1378270lrS c1378270lrS2 = c1378250lrQ2.LJFF;
                if (c1378270lrS2 != null) {
                    c1378270lrS2.LJFF(c1378250lrQ2.LJ);
                }
            }

            @Override // X.InterfaceC1378420lrh
            public final void LIZJ() {
                Boolean boolValueOf;
                C1378270lrS c1378270lrS2 = c1378250lrQ.LJFF;
                if (c1378270lrS2 != null) {
                    boolValueOf = Boolean.valueOf(c1378270lrS2.LJIIIIZZ());
                } else {
                    boolValueOf = null;
                }
                playerTextEditExtraView.LIZ(Intrinsics.areEqual(boolValueOf, Boolean.TRUE));
            }

            @Override // X.InterfaceC1378420lrh
            public final void LIZ(String str) {
                C1378250lrQ c1378250lrQ2 = c1378250lrQ;
                C1378270lrS c1378270lrS2 = c1378250lrQ2.LJFF;
                if (c1378270lrS2 != null) {
                    c1378270lrS2.LIZLLL(c1378250lrQ2.LJ, str);
                }
            }
        });
        Object systemService = playerTextEditExtraView.getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        c1378250lrQ.LIZIZ = (InputMethodManager) systemService;
        C1378250lrQ c1378250lrQ2 = playerTextEditController.LJIILJJIL;
        c1378250lrQ2.getClass();
        c1378250lrQ2.LJFF = playerTextEditController;
        playerTextEditController.LJFF = c1378270lrS;
        final PlayerTextEditView playerTextEditView2 = playerTextEditController.LIZ;
        if (playerTextEditView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
            playerTextEditView2 = null;
        }
        playerTextEditView2.getClass();
        Context context = playerTextEditView2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        playerTextEditView2.c = new C1378210lrM(context, new InterfaceC1378410lrg() { // from class: X.0lrZ
            @Override // X.InterfaceC1378410lrg
            public final void LIZ(C1113820eyv c1113820eyv, int i) {
                playerTextEditView2.LIZ(i);
                InterfaceC1378230lrO interfaceC1378230lrO = playerTextEditView2.d;
                if (interfaceC1378230lrO != null) {
                    interfaceC1378230lrO.LJIIJJI(c1113820eyv, i, null);
                }
            }

            @Override // X.InterfaceC1378410lrg
            public final void LIZIZ(C1113820eyv c1113820eyv, int i) {
                InterfaceC1378230lrO interfaceC1378230lrO = playerTextEditView2.d;
                if (interfaceC1378230lrO != null) {
                    interfaceC1378230lrO.LIZ(c1113820eyv, i);
                }
            }
        });
        RecyclerView recyclerView = playerTextEditView2.b;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textRecyleView");
            recyclerView = null;
        }
        C1378210lrM c1378210lrM2 = playerTextEditView2.c;
        if (c1378210lrM2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textEditRecyleViewAdapter");
            c1378210lrM2 = null;
        }
        recyclerView.setAdapter(c1378210lrM2);
        PlayerTextEditView playerTextEditView3 = playerTextEditController.LIZ;
        if (playerTextEditView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
            playerTextEditView3 = null;
        }
        playerTextEditView3.setEditListener(playerTextEditController);
        InterfaceC1378230lrO interfaceC1378230lrO = playerTextEditController.LJFF;
        if (interfaceC1378230lrO != null) {
            canvasSize = interfaceC1378230lrO.getCanvasSize();
        } else {
            canvasSize = null;
        }
        if (canvasSize != null) {
            InterfaceC1378230lrO interfaceC1378230lrO2 = playerTextEditController.LJFF;
            if (interfaceC1378230lrO2 != null) {
                canvasSize2 = interfaceC1378230lrO2.getCanvasSize();
            } else {
                canvasSize2 = null;
            }
            Intrinsics.checkNotNull(canvasSize2);
            playerTextEditController.LJIIIZ = canvasSize2[0];
            InterfaceC1378230lrO interfaceC1378230lrO3 = playerTextEditController.LJFF;
            if (interfaceC1378230lrO3 != null) {
                canvasSize3 = interfaceC1378230lrO3.getCanvasSize();
            } else {
                canvasSize3 = null;
            }
            Intrinsics.checkNotNull(canvasSize3);
            playerTextEditController.LJIIJ = canvasSize3[1];
        }
        C973010bJo c973010bJo = new C973010bJo();
        c973010bJo.LIZLLL = new C1378270lrS() { // from class: X.0lra
            @Override // X.C1378270lrS, X.InterfaceC1378230lrO
            public final void LJIIJ(int[] iArr, int i, int i2, C973020bJp c973020bJp) {
                InterfaceC1378230lrO interfaceC1378230lrO4 = playerTextEditController.LJFF;
                if (interfaceC1378230lrO4 != null) {
                    interfaceC1378230lrO4.LJIIJ(iArr, i, i2, c973020bJp);
                }
            }
        };
        playerTextEditController.LJIILIIL = c973010bJo;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._4a7_res_0x7f0ac4d7), new ACListenerS66S0100000_29(playerTextEditController, 1));
        playerTextEditController.LJI = new InterfaceC1378060lr7() { // from class: X.0lrX
            @Override // X.InterfaceC1378060lr7
            public final void LIZIZ(float f, float f2, float f3, int i, boolean z) {
            }

            @Override // X.InterfaceC1378060lr7
            public final void LIZ(float f, float f2, int i, boolean z) {
                if (!z) {
                    this.LIZ.LIZJ.play();
                    Function0<Unit> function0 = this.LIZ.LJFF;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            }
        };
        PlayerTextEditController playerTextEditController2 = this.LIZLLL;
        ArrayList<TextItem> arrayListLIZJ = C1113650eye.LIZJ(list);
        List<C1113820eyv> list2 = playerTextEditController2.LJIIL;
        if (list2 == null || list2.isEmpty()) {
            if (arrayListLIZJ.isEmpty()) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                Iterator<TextItem> it = arrayListLIZJ.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C1113820eyv(it.next()));
                }
            }
            playerTextEditController2.LJIIL = arrayList;
        }
        PlayerTextEditView playerTextEditView4 = playerTextEditController2.LIZ;
        if (playerTextEditView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
            playerTextEditView4 = null;
        }
        List<C1113820eyv> list3 = playerTextEditController2.LJIIL;
        playerTextEditView4.getClass();
        if (list3 != null && !list3.isEmpty()) {
            C1378210lrM c1378210lrM3 = playerTextEditView4.c;
            if (c1378210lrM3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textEditRecyleViewAdapter");
            } else {
                c1378210lrM = c1378210lrM3;
            }
            c1378210lrM.getClass();
            if (list3 != null && !list3.isEmpty()) {
                c1378210lrM.b = list3;
                c1378210lrM.notifyDataSetChanged();
            }
        }
    }

    public TextEditManager(FragmentActivity activity, ViewGroup parent, InterfaceC1097720eYx videoPresenter) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(videoPresenter, "videoPresenter");
        this.LIZ = activity;
        this.LIZIZ = parent;
        this.LIZJ = videoPresenter;
        this.LIZLLL = new PlayerTextEditController();
    }
}
