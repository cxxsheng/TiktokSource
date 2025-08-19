package Y;

import X.C0F1O;
import X.C0F24;
import X.C0F3B;
import X.C0F3L;
import X.C0F4V;
import X.C0F4W;
import X.C0F5E;
import X.C0F5S;
import X.C0F5V;
import X.C0F6L;
import X.C0FH2;
import X.C0FRQ;
import X.C0FTJ;
import X.C0FTM;
import X.C0FUK;
import X.C1IP8;
import X.C387180Ezx;
import X.C388350F4k;
import X.C388610F5k;
import X.C388650F5o;
import X.C389600F9f;
import X.C389690F9o;
import X.C395020FUb;
import X.C395030FUc;
import X.C395040FUd;
import X.InterfaceC387190Ezy;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.compose.dialog.DuxBottomComposeDialogFragment;
import com.bytedance.dux.compose.dialog.DuxCenterComposeDialogFragment;
import com.bytedance.dux.compose.dialog.DuxPadConfigDialogFragment;
import com.bytedance.dux.selection.DuxSelectionPanelView;
import com.bytedance.kmp.klay.ui.KlayModuleKt;
import com.bytedance.kmp.krouter.KRoutePage;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.SubScribeManagerPageEnterParam;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.Subcategory;
import com.bytedance.kmp.touch_infra.commonsubscibe.platform.landscape.CommonSubscribeLandscapePanel;
import com.bytedance.kmp.touch_infra.commonsubscibe.ui_layer.compose.page.impl.CommonSubscribeManageDetailPageComposeKt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class AObjectS734S0100000_8 implements Function2 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS734S0100000_8(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$10(AObjectS734S0100000_8 aObjectS734S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            C0F6L.LIZ(false, null, C0FTM.LIZIZ(c0f5s, -1250266368, new AObjectS734S0100000_8((CommonSubscribeLandscapePanel) aObjectS734S0100000_8.l0, 11)), c0f5s, 384, 3);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$11(AObjectS734S0100000_8 aObjectS734S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            ((CommonSubscribeLandscapePanel) aObjectS734S0100000_8.l0).getDialogContent().invoke(c0f5s, 0);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$13(AObjectS734S0100000_8 aObjectS734S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            ((KRoutePage) aObjectS734S0100000_8.l0).LJIIIIZZ(c0f5s, 0);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$15(AObjectS734S0100000_8 aObjectS734S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            KlayModuleKt.LIZ(null, null, null, null, C0FTM.LIZIZ(c0f5s, 184714147, new AObjectS823S0100000_8((SubScribeManagerPageEnterParam) aObjectS734S0100000_8.l0, 2)), c0f5s, 24576, 15);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$16(AObjectS734S0100000_8 aObjectS734S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            ((Function2) aObjectS734S0100000_8.l0).invoke(c0f5s, 0);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$17(AObjectS734S0100000_8 aObjectS734S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            ((Function2) aObjectS734S0100000_8.l0).invoke(c0f5s, 0);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$18(AObjectS734S0100000_8 aObjectS734S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            ((Function2) aObjectS734S0100000_8.l0).invoke(c0f5s, 0);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$19(AObjectS734S0100000_8 aObjectS734S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            C389600F9f c389600F9f = ((C389690F9o) aObjectS734S0100000_8.l0).LIZ;
            if (c389600F9f == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                c389600F9f = null;
            }
            C388610F5k.LIZ(c389600F9f, c0f5s, 0);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$20(AObjectS734S0100000_8 aObjectS734S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            KlayModuleKt.LIZ(null, null, null, null, C0FTM.LIZIZ(c0f5s, 1906849377, new AObjectS823S0100000_8((C389600F9f) aObjectS734S0100000_8.l0, 3)), c0f5s, 24576, 15);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS734S0100000_8 aObjectS734S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            ((DuxBottomComposeDialogFragment) aObjectS734S0100000_8.l0).getDialogContent().invoke(c0f5s, 0);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS734S0100000_8 aObjectS734S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            C0F6L.LIZ(false, null, C0FTM.LIZIZ(c0f5s, 1316592076, new AObjectS734S0100000_8((DuxBottomComposeDialogFragment) aObjectS734S0100000_8.l0, 3)), c0f5s, 384, 3);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS734S0100000_8 aObjectS734S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            ((DuxCenterComposeDialogFragment) aObjectS734S0100000_8.l0).getDialogContent().invoke(c0f5s, 0);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS734S0100000_8 aObjectS734S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            C0F6L.LIZ(false, null, C0FTM.LIZIZ(c0f5s, -897012382, new AObjectS734S0100000_8((DuxCenterComposeDialogFragment) aObjectS734S0100000_8.l0, 5)), c0f5s, 384, 3);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS734S0100000_8 aObjectS734S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            ((DuxPadConfigDialogFragment) aObjectS734S0100000_8.l0).getDialogContent().invoke(c0f5s, 0);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(AObjectS734S0100000_8 aObjectS734S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            C0F6L.LIZ(false, null, C0FTM.LIZIZ(c0f5s, -425515681, new AObjectS734S0100000_8((DuxPadConfigDialogFragment) aObjectS734S0100000_8.l0, 7)), c0f5s, 384, 3);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$9(AObjectS734S0100000_8 aObjectS734S0100000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            ((Function2) aObjectS734S0100000_8.l0).invoke(c0f5s, 0);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS734S0100000_8 aObjectS734S0100000_8, Object obj, Object obj2) {
        float fIntValue;
        float fIntValue2;
        float fIntValue3;
        float fIntValue4;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            C0FTJ c0ftj = ((DuxBottomComposeDialogFragment) aObjectS734S0100000_8.l0).getKmpDuxDialogSpec().LIZJ;
            if (c0ftj != null && (num4 = c0ftj.LIZ) != null) {
                fIntValue = num4.intValue();
            } else {
                fIntValue = 12;
            }
            C0FTJ c0ftj2 = ((DuxBottomComposeDialogFragment) aObjectS734S0100000_8.l0).getKmpDuxDialogSpec().LIZJ;
            if (c0ftj2 != null && (num3 = c0ftj2.LIZIZ) != null) {
                fIntValue2 = num3.intValue();
            } else {
                fIntValue2 = 12;
            }
            C0FTJ c0ftj3 = ((DuxBottomComposeDialogFragment) aObjectS734S0100000_8.l0).getKmpDuxDialogSpec().LIZJ;
            if (c0ftj3 != null && (num2 = c0ftj3.LIZJ) != null) {
                fIntValue3 = num2.intValue();
            } else {
                fIntValue3 = 12;
            }
            C0FTJ c0ftj4 = ((DuxBottomComposeDialogFragment) aObjectS734S0100000_8.l0).getKmpDuxDialogSpec().LIZJ;
            if (c0ftj4 != null && (num = c0ftj4.LIZLLL) != null) {
                fIntValue4 = num.intValue();
            } else {
                fIntValue4 = 12;
            }
            C0F5E.LIZ(fIntValue, fIntValue2, fIntValue3, fIntValue4, C0FTM.LIZIZ(c0f5s, 1230844925, new AObjectS734S0100000_8((DuxBottomComposeDialogFragment) aObjectS734S0100000_8.l0, 4)), c0f5s, 24576, 0);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS734S0100000_8 aObjectS734S0100000_8, Object obj, Object obj2) {
        float fIntValue;
        float fIntValue2;
        float fIntValue3;
        float fIntValue4;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            C0FTJ c0ftj = ((DuxCenterComposeDialogFragment) aObjectS734S0100000_8.l0).getKmpDuxDialogSpec().LIZJ;
            if (c0ftj != null && (num4 = c0ftj.LIZ) != null) {
                fIntValue = num4.intValue();
            } else {
                fIntValue = 12;
            }
            C0FTJ c0ftj2 = ((DuxCenterComposeDialogFragment) aObjectS734S0100000_8.l0).getKmpDuxDialogSpec().LIZJ;
            if (c0ftj2 != null && (num3 = c0ftj2.LIZIZ) != null) {
                fIntValue2 = num3.intValue();
            } else {
                fIntValue2 = 12;
            }
            C0FTJ c0ftj3 = ((DuxCenterComposeDialogFragment) aObjectS734S0100000_8.l0).getKmpDuxDialogSpec().LIZJ;
            if (c0ftj3 != null && (num2 = c0ftj3.LIZJ) != null) {
                fIntValue3 = num2.intValue();
            } else {
                fIntValue3 = 12;
            }
            C0FTJ c0ftj4 = ((DuxCenterComposeDialogFragment) aObjectS734S0100000_8.l0).getKmpDuxDialogSpec().LIZJ;
            if (c0ftj4 != null && (num = c0ftj4.LIZLLL) != null) {
                fIntValue4 = num.intValue();
            } else {
                fIntValue4 = 12;
            }
            C0F5E.LIZ(fIntValue, fIntValue2, fIntValue3, fIntValue4, C0FTM.LIZIZ(c0f5s, -982759533, new AObjectS734S0100000_8((DuxCenterComposeDialogFragment) aObjectS734S0100000_8.l0, 6)), c0f5s, 24576, 0);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$12(AObjectS734S0100000_8 aObjectS734S0100000_8, Object obj, Object obj2) {
        boolean z;
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            ArrayList arrayList = (ArrayList) aObjectS734S0100000_8.l0;
            c0f5s.LJIILJJIL(-483455358);
            C387180Ezx c387180Ezx = InterfaceC387190Ezy.LIZ;
            C0F3L c0f3l = C0F3B.LIZJ;
            C0F24.LIZ.getClass();
            C0FH2 c0fh2LIZ = C388650F5o.LIZ(c0f3l, C0F1O.LJIIL, c0f5s);
            c0f5s.LJIILJJIL(-1323940314);
            int iLIZ = C0F5V.LIZ(c0f5s);
            C0FRQ c0frqLJIIIZ = c0f5s.LJIIIZ();
            ComposeUiNode.LJFF.getClass();
            Function0<ComposeUiNode> function0 = ComposeUiNode.Companion.LIZIZ;
            ComposableLambdaImpl composableLambdaImplLIZ = C0F4W.LIZ(c387180Ezx);
            if (c0f5s.LJIL() instanceof C1IP8) {
                c0f5s.LJIIJ();
                if (c0f5s.LJIIL()) {
                    c0f5s.LJIIIIZZ(function0);
                } else {
                    c0f5s.LJFF();
                }
                C388350F4k.LIZ(c0f5s, c0fh2LIZ, ComposeUiNode.Companion.LJ);
                C388350F4k.LIZ(c0f5s, c0frqLJIIIZ, ComposeUiNode.Companion.LIZLLL);
                Function2<ComposeUiNode, Integer, Unit> function2 = ComposeUiNode.Companion.LJFF;
                if (c0f5s.LJIIL() || !Intrinsics.areEqual(c0f5s.LJII(), Integer.valueOf(iLIZ))) {
                    c0f5s.LJIILIIL(Integer.valueOf(iLIZ));
                    c0f5s.LJJI(Integer.valueOf(iLIZ), function2);
                }
                composableLambdaImplLIZ.invoke(new C0F4V(c0f5s), c0f5s, 0);
                c0f5s.LJIILJJIL(2058660585);
                int size = arrayList.size();
                c0f5s.LJIILJJIL(-1303986817);
                Iterator it = arrayList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Subcategory subcategory = (Subcategory) next;
                    if (i < size - 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    CommonSubscribeManageDetailPageComposeKt.LIZLLL(subcategory, z, c0f5s, 0);
                    i = i2;
                }
                c0f5s.LJJIJIIJI();
                c0f5s.LJJIJIIJI();
                c0f5s.LJIJJ();
                c0f5s.LJJIJIIJI();
                c0f5s.LJJIJIIJI();
            } else {
                C0F5V.LIZIZ();
                throw null;
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$14(AObjectS734S0100000_8 aObjectS734S0100000_8, Object obj, Object obj2) throws Throwable {
        List<SubscribeChannel> channelList;
        SubscribeChannel subscribeChannel;
        ConstraintLayout.LayoutParams layoutParams;
        DuxSelectionPanelView.SelectionItemData data = (DuxSelectionPanelView.SelectionItemData) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        if (Intrinsics.areEqual(data.LIZJ(), "接收") && (channelList = ((com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.Subcategory) aObjectS734S0100000_8.l0).getChannelList()) != null && (subscribeChannel = (SubscribeChannel) CollectionsKt___CollectionsKt.firstOrNull((List) channelList)) != null && viewGroup != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1544, viewGroup, true);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mu0);
            if (smartImageView != null) {
                CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                builderNewBuilder.cornersRadius(C0FUK.LIZIZ);
                smartImageView.setCircleOptions(builderNewBuilder.build());
                C395020FUb.LIZ.getClass();
                C395020FUb.LJFF(smartImageView, true);
                C395020FUb.LIZJ(smartImageView, subscribeChannel.getIconUrl(), "common_subscribe_manage_detail");
                ViewGroup.LayoutParams layoutParams2 = smartImageView.getLayoutParams();
                ConstraintLayout.LayoutParams layoutParams3 = null;
                Object obj3 = null;
                layoutParams3 = null;
                if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
                    Iterator<View> it = new C395040FUd(viewGroup).iterator();
                    while (true) {
                        C395030FUc c395030FUc = (C395030FUc) it;
                        if (!c395030FUc.hasNext()) {
                            break;
                        }
                        Object next = c395030FUc.next();
                        if (next instanceof ConstraintLayout) {
                            obj3 = next;
                            break;
                        }
                    }
                    View view = (View) obj3;
                    int id = 0;
                    if (view != null) {
                        if (view.getId() == -1) {
                            view.setId(R.id.tmc);
                            SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.framework.CommonSubscribeSubcategoryAdapter$generateItemViewDecorator$1.invoke()");
                        }
                        id = view.getId();
                    }
                    layoutParams.topToBottom = id;
                    layoutParams3 = layoutParams;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams3);
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_desc);
            if (textView != null) {
                textView.setText(subscribeChannel.getTextDesc());
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS734S0100000_8 aObjectS734S0100000_8, Object obj, Object obj2) {
        float fIntValue;
        float fIntValue2;
        float fIntValue3;
        float fIntValue4;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            C0FTJ c0ftj = ((DuxPadConfigDialogFragment) aObjectS734S0100000_8.l0).getKmpDuxDialogSpec().LIZJ;
            if (c0ftj != null && (num4 = c0ftj.LIZ) != null) {
                fIntValue = num4.intValue();
            } else {
                fIntValue = 12;
            }
            C0FTJ c0ftj2 = ((DuxPadConfigDialogFragment) aObjectS734S0100000_8.l0).getKmpDuxDialogSpec().LIZJ;
            if (c0ftj2 != null && (num3 = c0ftj2.LIZIZ) != null) {
                fIntValue2 = num3.intValue();
            } else {
                fIntValue2 = 12;
            }
            C0FTJ c0ftj3 = ((DuxPadConfigDialogFragment) aObjectS734S0100000_8.l0).getKmpDuxDialogSpec().LIZJ;
            if (c0ftj3 != null && (num2 = c0ftj3.LIZJ) != null) {
                fIntValue3 = num2.intValue();
            } else {
                fIntValue3 = 12;
            }
            C0FTJ c0ftj4 = ((DuxPadConfigDialogFragment) aObjectS734S0100000_8.l0).getKmpDuxDialogSpec().LIZJ;
            if (c0ftj4 != null && (num = c0ftj4.LIZLLL) != null) {
                fIntValue4 = num.intValue();
            } else {
                fIntValue4 = 12;
            }
            C0F5E.LIZ(fIntValue, fIntValue2, fIntValue3, fIntValue4, C0FTM.LIZIZ(c0f5s, -349113008, new AObjectS734S0100000_8((DuxPadConfigDialogFragment) aObjectS734S0100000_8.l0, 8)), c0f5s, 24576, 0);
        }
        return Unit.INSTANCE;
    }
}
