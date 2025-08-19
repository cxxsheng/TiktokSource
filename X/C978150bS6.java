package X;

import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.AtomicTaskPriority;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.AtomicTaskProvider;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.task.ShowPopViewParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bS6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978150bS6 extends AbstractC978140bS5<C978250bSG> {
    public ShowPopViewParams LJIIJJI;
    public float LJIIL = AtomicTaskPriority.DiamondBubblePriority.getPriority();
    public final C978260bSH LJIILIIL;

    @Override // X.AbstractC978990bTS
    public final float LIZIZ() {
        return this.LJIIL;
    }

    @Override // X.AbstractC978140bS5
    public final C978260bSH LJFF() {
        return this.LJIILIIL;
    }

    @Override // X.AbstractC978990bTS
    public final AbstractC978980bTR LIZ() {
        return new AbstractC977890bRg(this) { // from class: X.0bSG
            public final ShowPopViewParams LIZLLL;

            @Override // X.InterfaceC979120bTf
            public final String getId() {
                return AtomicTaskProvider.diamondBubbleTask.getTaskId();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "builder");
                this.LIZLLL = this.LJIIJJI;
            }

            @Override // X.AbstractC978980bTR, X.InterfaceC979120bTf
            public final void LJIIJ(C979040bTX context) {
                ShowPopViewParams showPopViewParams;
                ShowPopViewParams showPopViewParams2;
                Integer cardType;
                JsonObject popProps;
                String asString;
                int asInt;
                int asInt2;
                int asInt3;
                String asString2;
                String asString3;
                Intrinsics.checkNotNullParameter(context, "context");
                Fragment fragment = context.LIZIZ;
                if (fragment != null && fragment.getActivity() != null && (showPopViewParams = this.LIZLLL) != null) {
                    Integer cardType2 = showPopViewParams.getCardType();
                    int asInt4 = 0;
                    if (cardType2 == null) {
                        cardType2 = 0;
                    }
                    if (cardType2.intValue() > 0 && (showPopViewParams2 = this.LIZLLL) != null && (cardType = showPopViewParams2.getCardType()) != null) {
                        int iIntValue = cardType.intValue();
                        String showName = showPopViewParams2.getShowName();
                        if (showName != null && (popProps = showPopViewParams2.getPopProps()) != null) {
                            Integer bubbleType = showPopViewParams2.getBubbleType();
                            if (bubbleType == null) {
                                bubbleType = 0;
                            }
                            int iIntValue2 = bubbleType.intValue();
                            String anchorViewName = showPopViewParams2.getAnchorViewName();
                            try {
                                JsonElement jsonElement = popProps.get("message");
                                if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
                                    asString = "";
                                }
                                JsonElement jsonElement2 = popProps.get("rectangle_offsetX_new");
                                if (jsonElement2 != null) {
                                    asInt = jsonElement2.getAsInt();
                                } else {
                                    asInt = 0;
                                }
                                JsonElement jsonElement3 = popProps.get("rectangle_offsetY");
                                if (jsonElement3 != null) {
                                    asInt2 = jsonElement3.getAsInt();
                                } else {
                                    asInt2 = 0;
                                }
                                JsonElement jsonElement4 = popProps.get("arrow_offsetX");
                                if (jsonElement4 != null) {
                                    asInt3 = jsonElement4.getAsInt();
                                } else {
                                    asInt3 = 0;
                                }
                                JsonElement jsonElement5 = popProps.get("bg_color");
                                if (jsonElement5 == null || (asString2 = jsonElement5.getAsString()) == null) {
                                    asString2 = "";
                                }
                                JsonElement jsonElement6 = popProps.get("duration");
                                if (jsonElement6 != null) {
                                    asInt4 = jsonElement6.getAsInt();
                                }
                                JsonElement jsonElement7 = popProps.get("icon");
                                if (jsonElement7 == null || (asString3 = jsonElement7.getAsString()) == null) {
                                    asString3 = "";
                                }
                                C976240bP1.LIZ(context.LIZIZ).f7929m.setValue(new C984020bbZ(iIntValue, showName, new C994410bsK(asString, Integer.valueOf(asInt), Integer.valueOf(asInt2), Integer.valueOf(asInt3), asString2, Integer.valueOf(asInt4), asString3, anchorViewName, Integer.valueOf(iIntValue2), C021S.LJIIIIZZ(this.LIZLLL))));
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.dia.ta.dia43", "pad", "java/lang/Throwable", ProfileManager.VERSION);
                                Object objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                                Result.m1865boximpl(objCreateFailure);
                            }
                        }
                    }
                }
            }
        };
    }

    public C978150bS6() {
        C978260bSH c978260bSH = new C978260bSH();
        c978260bSH.LJFF("bubble");
        c978260bSH.LJ("order_bubble");
        c978260bSH.LJI(2);
        this.LJIILIIL = c978260bSH;
    }

    @Override // X.AbstractC978990bTS
    public final void LJ(float f) {
        this.LJIIL = f;
    }

    @Override // X.AbstractC978990bTS
    public final AbstractC978990bTS<?> LIZLLL(AtomicTaskStruct struct) {
        Unit unit;
        Intrinsics.checkNotNullParameter(struct, "struct");
        String data = struct.getData();
        if (data == null) {
            unit = null;
        } else {
            try {
                this.LJIIJJI = (ShowPopViewParams) C021T.LIZ(data, ShowPopViewParams.class);
                unit = Unit.INSTANCE;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.dia.ta.dia23", "ind", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return this;
            }
        }
        Result.m1866constructorimpl(unit);
        return this;
    }
}
