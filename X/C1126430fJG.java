package X;

import Y.ACListenerS38S0200000_25;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.normalize.NormalizedExtendData;
import com.ss.android.ugc.pendant.business_priority.PendantBusinessType;
import com.ss.android.ugc.pendant.dylite_video_task.DyVideoTaskState;
import com.ss.android.ugc.pendant.normalize.NormalizedConstants$ClickLandingType;
import com.ss.android.ugc.pendant.pendant_optimize.block.BlockType;
import com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fJG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1126430fJG extends AbsBlockComponent<AbstractC1130440fPj> implements InterfaceC1126000fIZ {
    public final Lazy c;
    public NormalizedExtendData d;
    public C1127330fKi e;

    @Override // X.AbstractC1133610fUq
    public final String LJJLIIJ() {
        return "video_task_normalized_adapter";
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final AbstractC1130440fPj LLLFF(ViewGroup pendant, InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        return null;
    }

    @Override // X.InterfaceC1126000fIZ
    public final void LLLLIIIILLL(DyVideoTaskState state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final BlockType LJJLJ() {
        return BlockType.MAIN_BODY;
    }

    @Override // X.InterfaceC1126000fIZ
    public final void LJJJLZIJ() {
        this.d = null;
        InterfaceC1132230fSc interfaceC1132230fScLLLLLL = LLLLLL();
        if (interfaceC1132230fScLLLLLL != null) {
            interfaceC1132230fScLLLLLL.LLI("biz_dylite_video_task_extend_start", null);
        }
    }

    @Override // X.InterfaceC1126000fIZ
    public final void LLLILZ() {
        InterfaceC1132230fSc interfaceC1132230fScLLLLLL = LLLLLL();
        if (interfaceC1132230fScLLLLLL != null) {
            interfaceC1132230fScLLLLLL.LJIJI("biz_dylite_video_task_capsule");
        }
    }

    public final InterfaceC1132230fSc LLLLLL() {
        return (InterfaceC1132230fSc) this.c.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1126430fJG(C1126400fJD ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 455));
        DyVideoTaskState dyVideoTaskState = DyVideoTaskState.NOT_START;
    }

    public static String LLZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return NormalizedConstants$ClickLandingType.NONE.getType();
            }
            if (num.intValue() == 1) {
                return NormalizedConstants$ClickLandingType.TASK_PAGE.getType();
            }
            if (num.intValue() == 3) {
                return NormalizedConstants$ClickLandingType.DETAIL.getType();
            }
        }
        return NormalizedConstants$ClickLandingType.NONE.getType();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ee A[PHI: r1
      0x00ee: PHI (r1v5 java.lang.String) = (r1v1 java.lang.String), (r1v7 java.lang.String) binds: [B:30:0x00ec, B:28:0x00e9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC1126000fIZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIL(X.InterfaceC1102410egW r28, java.lang.String r29) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1126430fJG.LJJLIL(X.0egW, java.lang.String):void");
    }

    @Override // X.InterfaceC1126000fIZ
    public final void LJLZ(String title, String subTitle, final InterfaceC1102410egW interfaceC1102410egW) {
        InterfaceC1132230fSc interfaceC1132230fScLLLLLL;
        NormalizedExtendData normalizedExtendData;
        C789420UrB c789420UrBLIZ;
        String strLIZLLL;
        ViewOnClickListenerC1127110fKM viewOnClickListenerC1127110fKMLLLI;
        Integer numLIZ;
        C1103920eix c1103920eixLJII;
        String strLJI;
        C1103920eix c1103920eixLJII2;
        C1103550eiM c1103550eiMLIZLLL;
        C1106490en6 c1106490en6LIZLLL;
        C1108330eq4 c1108330eq4LJI;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        NormalizedExtendData normalizedExtendData2 = this.d;
        ViewOnClickListenerC1127110fKM viewOnClickListenerC1127110fKMLLLI2 = null;
        if (normalizedExtendData2 == null) {
            if (interfaceC1102410egW != null && (c1103550eiMLIZLLL = interfaceC1102410egW.LIZLLL()) != null && (c1106490en6LIZLLL = c1103550eiMLIZLLL.LIZLLL()) != null && (c1108330eq4LJI = c1106490en6LIZLLL.LJI()) != null) {
                c789420UrBLIZ = c1108330eq4LJI.LIZ();
            } else {
                c789420UrBLIZ = null;
            }
            int priority = PendantBusinessType.VIDEO_TASK.getPriority();
            String type = NormalizedExtendData.ExtendType.PERMANENT.getType();
            Pair[] pairArr = new Pair[2];
            String str = "";
            if (interfaceC1102410egW == null || (c1103920eixLJII2 = interfaceC1102410egW.LJII()) == null || (strLIZLLL = c1103920eixLJII2.LIZLLL()) == null) {
                strLIZLLL = "";
            }
            pairArr[0] = TuplesKt.to("activity_name", strLIZLLL);
            if (interfaceC1102410egW != null && (c1103920eixLJII = interfaceC1102410egW.LJII()) != null && (strLJI = c1103920eixLJII.LJI()) != null) {
                str = strLJI;
            }
            pairArr[1] = TuplesKt.to("task_id", str);
            Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            String strLIZIZ = null;
            C1133120fU3 c1133120fU3 = new C1133120fU3(null, NormalizedConstants$ClickLandingType.TASK_PAGE.getType(), null, null, null);
            InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) this.a.query(InterfaceC1132230fSc.class);
            if (interfaceC1132230fSc != null) {
                viewOnClickListenerC1127110fKMLLLI = interfaceC1132230fSc.LLLI("biz_dylite_video_task_extend_start", type, c1133120fU3, mapMapOf);
            } else {
                viewOnClickListenerC1127110fKMLLLI = null;
            }
            if (c789420UrBLIZ != null) {
                strLIZIZ = c789420UrBLIZ.LIZIZ();
                numLIZ = c789420UrBLIZ.LIZ();
            } else {
                numLIZ = null;
            }
            C1133120fU3 c1133120fU32 = new C1133120fU3(strLIZIZ, LLZ(numLIZ), null, null, null);
            InterfaceC1132230fSc interfaceC1132230fSc2 = (InterfaceC1132230fSc) this.a.query(InterfaceC1132230fSc.class);
            if (interfaceC1132230fSc2 != null) {
                viewOnClickListenerC1127110fKMLLLI2 = interfaceC1132230fSc2.LLLI("biz_dylite_video_task_extend_start", type, c1133120fU32, mapMapOf);
            }
            this.d = new NormalizedExtendData(new C1133130fU4(new C1132900fTh(CollectionsKt__CollectionsJVMKt.listOf(new C1132940fTl(title, "#FFFFFF", true, null, 15.0f, "text_type_dylite_video_task_extend_title")), null, null, null, null, false, null, null, 254), new C1132900fTh(CollectionsKt__CollectionsJVMKt.listOf(new C1132940fTl(subTitle, "#FFFFFF", false, null, 12.0f, "text_type_dylite_video_task_extend_sub_title")), null, null, null, null, false, null, null, 254), 0, 0, 0, new ACListenerS38S0200000_25(interfaceC1102410egW, viewOnClickListenerC1127110fKMLLLI2, 8), new ACListenerS38S0200000_25(interfaceC1102410egW, viewOnClickListenerC1127110fKMLLLI, 9), 124), "biz_dylite_video_task_extend_start", 0L, priority, type, mapMapOf, 4);
            InterfaceC1132230fSc interfaceC1132230fScLLLLLL2 = LLLLLL();
            if (interfaceC1132230fScLLLLLL2 != null) {
                interfaceC1132230fScLLLLLL2.LLLLZ(this.d, new C1126450fJI() { // from class: X.0epe
                    @Override // X.C1126450fJI, X.InterfaceC1133320fUN
                    public final void LIZIZ(boolean z) {
                        String strLJI2;
                        C1103920eix c1103920eixLJII3;
                        String strLIZLLL2;
                        C1103920eix c1103920eixLJII4;
                        InterfaceC1102410egW interfaceC1102410egW2 = interfaceC1102410egW;
                        String str2 = "";
                        if (interfaceC1102410egW2 == null || (c1103920eixLJII4 = interfaceC1102410egW2.LJII()) == null || (strLJI2 = c1103920eixLJII4.LJI()) == null) {
                            strLJI2 = "";
                        }
                        InterfaceC1102410egW interfaceC1102410egW3 = interfaceC1102410egW;
                        if (interfaceC1102410egW3 != null && (c1103920eixLJII3 = interfaceC1102410egW3.LJII()) != null && (strLIZLLL2 = c1103920eixLJII3.LIZLLL()) != null) {
                            str2 = strLIZLLL2;
                        }
                        C1108050epc.LIZ = true;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("pendant_id", strLJI2);
                        eventMapBuilderNewBuilder.appendParam("activity_name", str2);
                        eventMapBuilderNewBuilder.appendParam("timer_status", "wait");
                        eventMapBuilderNewBuilder.appendParam("type", "expand");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("feedpage_activity_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.pendant_base.dylite_video_task.DyliteVideoTaskAppLog", "com.ss.android.ugc.pendant_base.dylite_video_task.DyliteVideoTaskAppLog", "mobStartExtendShow", "(Ljava/lang/String;Ljava/lang/String;Z)V", "0");
                    }
                });
                return;
            }
            return;
        }
        if ((!normalizedExtendData2.LJ("biz_dylite_video_task_extend_start", "text_type_dylite_video_task_extend_title", title) && ((normalizedExtendData = this.d) == null || !normalizedExtendData.LJ("biz_dylite_video_task_extend_start", "text_type_dylite_video_task_extend_sub_title", subTitle))) || (interfaceC1132230fScLLLLLL = LLLLLL()) == null) {
            return;
        }
        interfaceC1132230fScLLLLLL.LLLLZ(this.d, null);
    }

    @Override // X.InterfaceC1126000fIZ
    public final void LJJJLIIL(String title, String subTitle, long j, final InterfaceC1102410egW interfaceC1102410egW) {
        C789420UrB c789420UrBLIZ;
        String strLIZLLL;
        ViewOnClickListenerC1127110fKM viewOnClickListenerC1127110fKMLLLI;
        Integer numLIZ;
        C1103920eix c1103920eixLJII;
        String strLJI;
        C1103920eix c1103920eixLJII2;
        C1103550eiM c1103550eiMLIZLLL;
        C1106490en6 c1106490en6LIZLLL;
        C1108330eq4 c1108330eq4LIZIZ;
        long j2 = j;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        ViewOnClickListenerC1127110fKM viewOnClickListenerC1127110fKMLLLI2 = null;
        if (interfaceC1102410egW != null && (c1103550eiMLIZLLL = interfaceC1102410egW.LIZLLL()) != null && (c1106490en6LIZLLL = c1103550eiMLIZLLL.LIZLLL()) != null && (c1108330eq4LIZIZ = c1106490en6LIZLLL.LIZIZ()) != null) {
            c789420UrBLIZ = c1108330eq4LIZIZ.LIZ();
        } else {
            c789420UrBLIZ = null;
        }
        int priority = PendantBusinessType.VIDEO_TASK.getPriority();
        String type = NormalizedExtendData.ExtendType.NORMAL.getType();
        if (j2 < 5000) {
            j2 = 5000;
        }
        Pair[] pairArr = new Pair[2];
        String str = "";
        if (interfaceC1102410egW == null || (c1103920eixLJII2 = interfaceC1102410egW.LJII()) == null || (strLIZLLL = c1103920eixLJII2.LIZLLL()) == null) {
            strLIZLLL = "";
        }
        pairArr[0] = TuplesKt.to("activity_name", strLIZLLL);
        if (interfaceC1102410egW != null && (c1103920eixLJII = interfaceC1102410egW.LJII()) != null && (strLJI = c1103920eixLJII.LJI()) != null) {
            str = strLJI;
        }
        pairArr[1] = TuplesKt.to("task_id", str);
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        String strLIZIZ = null;
        C1133120fU3 c1133120fU3 = new C1133120fU3(null, NormalizedConstants$ClickLandingType.TASK_PAGE.getType(), null, null, null);
        InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) this.a.query(InterfaceC1132230fSc.class);
        if (interfaceC1132230fSc != null) {
            viewOnClickListenerC1127110fKMLLLI = interfaceC1132230fSc.LLLI("biz_dylite_video_task_extend_end", type, c1133120fU3, mapMapOf);
        } else {
            viewOnClickListenerC1127110fKMLLLI = null;
        }
        if (c789420UrBLIZ != null) {
            strLIZIZ = c789420UrBLIZ.LIZIZ();
            numLIZ = c789420UrBLIZ.LIZ();
        } else {
            numLIZ = null;
        }
        C1133120fU3 c1133120fU32 = new C1133120fU3(strLIZIZ, LLZ(numLIZ), null, null, null);
        InterfaceC1132230fSc interfaceC1132230fSc2 = (InterfaceC1132230fSc) this.a.query(InterfaceC1132230fSc.class);
        if (interfaceC1132230fSc2 != null) {
            viewOnClickListenerC1127110fKMLLLI2 = interfaceC1132230fSc2.LLLI("biz_dylite_video_task_extend_end", type, c1133120fU32, mapMapOf);
        }
        NormalizedExtendData normalizedExtendData = new NormalizedExtendData(new C1133130fU4(new C1132900fTh(CollectionsKt__CollectionsJVMKt.listOf(new C1132940fTl(title, "#FFFFFF", true, null, 15.0f, "text_type_dylite_video_task_extend_title")), null, null, null, null, false, null, null, 254), new C1132900fTh(CollectionsKt__CollectionsJVMKt.listOf(new C1132940fTl(subTitle, "#FFC531", false, null, 12.0f, "text_type_dylite_video_task_extend_sub_title")), null, null, new C1126820fJt(null, Integer.valueOf(R.drawable.__res_0x7f084b76), "#FFC531", 11, 11, 25), 2, false, null, null, 230), 0, 0, 0, new ACListenerS38S0200000_25(interfaceC1102410egW, viewOnClickListenerC1127110fKMLLLI2, 6), new ACListenerS38S0200000_25(interfaceC1102410egW, viewOnClickListenerC1127110fKMLLLI, 7), 124), "biz_dylite_video_task_extend_end", j2, priority, type, mapMapOf);
        InterfaceC1132230fSc interfaceC1132230fScLLLLLL = LLLLLL();
        if (interfaceC1132230fScLLLLLL != null) {
            interfaceC1132230fScLLLLLL.LLLLZ(normalizedExtendData, new C1126450fJI() { // from class: X.0epd
                @Override // X.C1126450fJI, X.InterfaceC1133320fUN
                public final void LIZIZ(boolean z) {
                    String strLJI2;
                    C1103920eix c1103920eixLJII3;
                    String strLIZLLL2;
                    C1103920eix c1103920eixLJII4;
                    InterfaceC1102410egW interfaceC1102410egW2 = interfaceC1102410egW;
                    String str2 = "";
                    if (interfaceC1102410egW2 == null || (c1103920eixLJII4 = interfaceC1102410egW2.LJII()) == null || (strLJI2 = c1103920eixLJII4.LJI()) == null) {
                        strLJI2 = "";
                    }
                    InterfaceC1102410egW interfaceC1102410egW3 = interfaceC1102410egW;
                    if (interfaceC1102410egW3 != null && (c1103920eixLJII3 = interfaceC1102410egW3.LJII()) != null && (strLIZLLL2 = c1103920eixLJII3.LIZLLL()) != null) {
                        str2 = strLIZLLL2;
                    }
                    C1108050epc.LIZIZ = true;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("pendant_id", strLJI2);
                    eventMapBuilderNewBuilder.appendParam("activity_name", str2);
                    eventMapBuilderNewBuilder.appendParam("timer_status", "done");
                    eventMapBuilderNewBuilder.appendParam("type", "expand");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("feedpage_activity_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.pendant_base.dylite_video_task.DyliteVideoTaskAppLog", "com.ss.android.ugc.pendant_base.dylite_video_task.DyliteVideoTaskAppLog", "mobFinishExtendShow", "(Ljava/lang/String;Ljava/lang/String;Z)V", "0");
                }
            });
        }
    }
}
