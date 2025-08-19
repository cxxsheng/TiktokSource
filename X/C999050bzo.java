package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.utils.ThreadUtils;
import com.bytedance.locallife.aweme.groupon.struct.NearbyUnderTakeBubbleStruct;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bzo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C999050bzo implements InterfaceC994300bs9 {
    public static final /* synthetic */ int LJ = 0;
    public final NearbyUnderTakeBubbleStruct LIZ;
    public volatile boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;

    public final boolean LIZIZ() {
        if (!this.LIZLLL && !this.LIZJ) {
            return false;
        }
        return true;
    }

    public final void LIZJ() {
        Integer triggerType = this.LIZ.getTriggerType();
        if (triggerType != null && triggerType.intValue() == 4) {
            LIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0bzn] */
    @Override // X.InterfaceC994300bs9
    public final void LIZ() {
        Object objCreateFailure;
        Integer triggerType;
        Integer triggerType2;
        String nearbyBubbleComponentId;
        String str;
        if (!this.LIZIZ) {
            this.LIZIZ = true;
            String bubbleStruct = this.LIZ.getBubbleStruct();
            if (bubbleStruct != null && bubbleStruct.length() != 0) {
                NearbyUnderTakeBubbleStruct bubbleStruct2 = this.LIZ;
                final ?? r5 = new InterfaceC999170c00() { // from class: X.0bzn
                    @Override // X.InterfaceC999170c00
                    public final void LIZ(NearbyGeneralBubbleStruct bubbleStruct3) {
                        Intrinsics.checkNotNullParameter(bubbleStruct3, "bubbleStruct");
                        Integer type = bubbleStruct3.getType();
                        if (type != null) {
                            if (type.intValue() == 25 || type.intValue() == 26) {
                                C998990bzi.LIZJ(4, "tab", "homepage_life_guidance_click");
                            }
                        }
                    }

                    @Override // X.InterfaceC999170c00
                    public final void LIZIZ(NearbyGeneralBubbleStruct bubbleStruct3) {
                        Intrinsics.checkNotNullParameter(bubbleStruct3, "bubbleStruct");
                        Integer type = bubbleStruct3.getType();
                        if (type != null && (type.intValue() == 25 || type.intValue() == 26)) {
                            this.LIZ.LIZJ = true;
                            C998990bzi.LIZLLL("tab", "homepage_life_guidance_show");
                        }
                        C979490bUG.LIZ(new C978570bSm("bubble", "top_bubble", true), C979750bUg.LIZJ(Integer.valueOf(bubbleStruct3.getPageType())));
                    }

                    @Override // X.InterfaceC999170c00
                    public final void LIZLLL(NearbyGeneralBubbleStruct bubbleStruct3) {
                        Intrinsics.checkNotNullParameter(bubbleStruct3, "bubbleStruct");
                        Integer type = bubbleStruct3.getType();
                        if (type != null && (type.intValue() == 25 || type.intValue() == 26)) {
                            C999050bzo c999050bzo = this.LIZ;
                            c999050bzo.LIZJ = false;
                            c999050bzo.LIZLLL = false;
                        }
                        C979490bUG.LIZ(new C978570bSm("bubble", "top_bubble", false), C979750bUg.LIZJ(Integer.valueOf(bubbleStruct3.getPageType())));
                    }

                    public final void LJ(NearbyGeneralBubbleStruct bubbleStruct3) {
                        Intrinsics.checkNotNullParameter(bubbleStruct3, "bubbleStruct");
                        Integer type = bubbleStruct3.getType();
                        if (type != null) {
                            if (type.intValue() == 25 || type.intValue() == 26) {
                                this.LIZ.LIZLLL = true;
                            }
                        }
                    }

                    @Override // X.InterfaceC999170c00
                    public final void LIZJ(NearbyGeneralBubbleStruct bubbleStruct3, String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        Intrinsics.checkNotNullParameter(bubbleStruct3, "bubbleStruct");
                        this.LIZ.LIZLLL = false;
                        C979490bUG.LIZ(new C978570bSm("bubble", "top_bubble", false), C979750bUg.LIZJ(Integer.valueOf(bubbleStruct3.getPageType())));
                    }
                };
                Intrinsics.checkNotNullParameter(bubbleStruct2, "bubbleStruct");
                try {
                    objCreateFailure = (NearbyGeneralBubbleStruct) C09E0.LIZ().fromJson(bubbleStruct2.getBubbleStruct(), NearbyGeneralBubbleStruct.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas1.bub9.und4", "sund2takbub", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1873isSuccessimpl(objCreateFailure)) {
                    final NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = (NearbyGeneralBubbleStruct) objCreateFailure;
                    if (nearbyGeneralBubbleStruct == null || (((triggerType = bubbleStruct2.getTriggerType()) == null || triggerType.intValue() != 1) && ((triggerType2 = bubbleStruct2.getTriggerType()) == null || triggerType2.intValue() != 4))) {
                        Intrinsics.checkNotNull(nearbyGeneralBubbleStruct);
                        r5.LIZJ(nearbyGeneralBubbleStruct, "data error");
                    } else {
                        if (!C1004880c9D.LIZJ(C979750bUg.LIZJ(Integer.valueOf(nearbyGeneralBubbleStruct.getPageType())))) {
                            str = "common_freq";
                        } else {
                            NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
                            if (!NearbyGeneralBubbleManager.LJIILL(nearbyGeneralBubbleStruct)) {
                                str = "self_freq";
                            } else {
                                String strLIZIZ = C1004810c96.LIZIZ(C979750bUg.LIZJ(Integer.valueOf(nearbyGeneralBubbleStruct.getPageType())));
                                String bubbleText = nearbyGeneralBubbleStruct.getBubbleText();
                                String str2 = "";
                                if (bubbleText == null) {
                                    bubbleText = "";
                                }
                                AbstractC1022410cbU abstractC1022410cbULIZ = C1004890c9E.LIZ(strLIZIZ, bubbleText, nearbyGeneralBubbleStruct);
                                if (C979750bUg.LIZJ(Integer.valueOf(nearbyGeneralBubbleStruct.getPageType())) != NearbyPageType.TAB_GROUP_BUY ? (nearbyBubbleComponentId = nearbyGeneralBubbleStruct.getNearbyBubbleComponentId()) != null : (nearbyBubbleComponentId = nearbyGeneralBubbleStruct.getGrouponBubbleComponentId()) != null) {
                                    str2 = nearbyBubbleComponentId;
                                }
                                abstractC1022410cbULIZ.LIZIZ = str2;
                                r5.LJ(nearbyGeneralBubbleStruct);
                                C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                                if (mPFHomeTabBubbleAbility != null) {
                                    mPFHomeTabBubbleAbility.Cb0(abstractC1022410cbULIZ, new InterfaceC1005100c9Z() { // from class: X.0bzz
                                        @Override // X.InterfaceC1005100c9Z
                                        public final void LIZ() {
                                            InterfaceC999170c00 interfaceC999170c00 = r5;
                                            if (interfaceC999170c00 != null) {
                                                interfaceC999170c00.LIZ(nearbyGeneralBubbleStruct);
                                            }
                                        }

                                        @Override // X.InterfaceC1005100c9Z
                                        public final void onDismiss() {
                                            InterfaceC999170c00 interfaceC999170c00 = r5;
                                            if (interfaceC999170c00 != null) {
                                                interfaceC999170c00.LIZLLL(nearbyGeneralBubbleStruct);
                                            }
                                        }

                                        @Override // X.InterfaceC1005100c9Z
                                        public final void onShow() {
                                            C1004880c9D.LIZ(C979750bUg.LIZJ(Integer.valueOf(nearbyGeneralBubbleStruct.getPageType())));
                                            Object obj = C983070ba2.LIZ;
                                            C983070ba2.LIZ(nearbyGeneralBubbleStruct.getFreqKeyArray());
                                            InterfaceC999170c00 interfaceC999170c00 = r5;
                                            if (interfaceC999170c00 != null) {
                                                interfaceC999170c00.LIZIZ(nearbyGeneralBubbleStruct);
                                            }
                                        }

                                        @Override // X.InterfaceC1005100c9Z
                                        public final void onFail(String failMessage) {
                                            Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                                            InterfaceC999170c00 interfaceC999170c00 = r5;
                                            if (interfaceC999170c00 != null) {
                                                interfaceC999170c00.LIZJ(nearbyGeneralBubbleStruct, failMessage);
                                            }
                                        }
                                    });
                                }
                            }
                        }
                        r5.LIZJ(nearbyGeneralBubbleStruct, str);
                    }
                }
                ThreadUtils.LIZIZ(new Runnable() { // from class: X.0bzw
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C999050bzo c999050bzo = this.a;
                        if (!c999050bzo.LIZJ && c999050bzo.LIZLLL) {
                            c999050bzo.LIZLLL = false;
                        }
                    }
                }, PageSessionHandleDelay.DEFAULT);
            }
        }
    }

    public C999050bzo(NearbyUnderTakeBubbleStruct nearbyUnderTakeBubbleStruct) {
        this.LIZ = nearbyUnderTakeBubbleStruct;
    }
}
