package com.bytedance.android.live.messagewindow.framework;

import X.InterfaceC1623670sFG;
import X.InterfaceC1623810sFU;
import android.view.View;
import com.bytedance.android.live.messagewindow.framework.process.MsgWindowPositionAdjuster;
import com.bytedance.android.live.room.api.messagewindow.process.MsgWindowAdjustSource;
import com.bytedance.android.live.room.api.messagewindow.service.ICardInnerService;
import com.bytedance.android.live.utility.ServiceManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class CardInnerService implements ICardInnerService {
    @Override // com.bytedance.android.live.room.api.messagewindow.service.ICardInnerService
    public InterfaceC1623810sFU getMsgWindowAdjustStrategyFilter() {
        return new InterfaceC1623810sFU() { // from class: X.0sFR
            /* JADX WARN: Type inference failed for: r0v1, types: [X.0sFO] */
            @Override // X.InterfaceC1623810sFU
            public final C1623750sFO LIZ(C1623760sFP liveComponentsStatusHolder) {
                Intrinsics.checkNotNullParameter(liveComponentsStatusHolder, "liveComponentsStatusHolder");
                return new InterfaceC1623800sFT(liveComponentsStatusHolder) { // from class: X.0sFO
                    public final InterfaceC1623790sFS LIZ;

                    @Override // X.InterfaceC1623800sFT
                    public final float LIZ() {
                        HashMap<MsgWindowAdjustSource, C1623740sFN> configs;
                        InterfaceC1623790sFS interfaceC1623790sFS = this.LIZ;
                        float fMax = 0.0f;
                        if (interfaceC1623790sFS != null && (configs = interfaceC1623790sFS.getConfigs()) != null) {
                            for (Map.Entry<MsgWindowAdjustSource, C1623740sFN> entry : configs.entrySet()) {
                                Float f = entry.getValue().LIZLLL;
                                if (f != null) {
                                    float fFloatValue = f.floatValue();
                                    if (entry.getValue().LIZ) {
                                        fMax = Math.max(fMax, fFloatValue + fMax);
                                    }
                                }
                            }
                        }
                        return fMax;
                    }

                    @Override // X.InterfaceC1623800sFT
                    public final float LIZIZ() {
                        HashMap<MsgWindowAdjustSource, C1623740sFN> configs;
                        InterfaceC1623790sFS interfaceC1623790sFS = this.LIZ;
                        float fMax = 0.0f;
                        if (interfaceC1623790sFS != null && (configs = interfaceC1623790sFS.getConfigs()) != null) {
                            for (Map.Entry<MsgWindowAdjustSource, C1623740sFN> entry : configs.entrySet()) {
                                Float f = entry.getValue().LIZJ;
                                if (f != null) {
                                    float fFloatValue = f.floatValue();
                                    if (entry.getValue().LIZ) {
                                        fMax = Math.max(fMax, fFloatValue + fMax);
                                    }
                                }
                            }
                        }
                        return fMax;
                    }

                    @Override // X.InterfaceC1623800sFT
                    public final float LIZJ() {
                        HashMap<MsgWindowAdjustSource, C1623740sFN> configs;
                        InterfaceC1623790sFS interfaceC1623790sFS = this.LIZ;
                        float fMax = 0.0f;
                        if (interfaceC1623790sFS != null && (configs = interfaceC1623790sFS.getConfigs()) != null) {
                            for (Map.Entry<MsgWindowAdjustSource, C1623740sFN> entry : configs.entrySet()) {
                                Float f = entry.getValue().LJ;
                                if (f != null) {
                                    float fFloatValue = f.floatValue();
                                    if (entry.getValue().LIZ) {
                                        fMax = Math.max(fMax, fFloatValue + fMax);
                                    }
                                }
                            }
                        }
                        return fMax;
                    }

                    @Override // X.InterfaceC1623800sFT
                    public final float LIZLLL() {
                        HashMap<MsgWindowAdjustSource, C1623740sFN> configs;
                        InterfaceC1623790sFS interfaceC1623790sFS = this.LIZ;
                        float fMax = 0.0f;
                        if (interfaceC1623790sFS != null && (configs = interfaceC1623790sFS.getConfigs()) != null) {
                            for (Map.Entry<MsgWindowAdjustSource, C1623740sFN> entry : configs.entrySet()) {
                                Float f = entry.getValue().LIZIZ;
                                if (f != null) {
                                    float fFloatValue = f.floatValue();
                                    if (entry.getValue().LIZ) {
                                        fMax = Math.max(fMax, fFloatValue + fMax);
                                    }
                                }
                            }
                        }
                        return fMax;
                    }

                    {
                        Intrinsics.checkNotNullParameter(liveComponentsStatusHolder, "liveComponentsStatusHolder");
                        this.LIZ = liveComponentsStatusHolder;
                    }
                };
            }
        };
    }

    public CardInnerService() {
        ServiceManager.registerService(ICardInnerService.class, this);
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.ICardInnerService
    public InterfaceC1623670sFG createMsgWindowPositionAdjuster(View cardContainer) {
        Intrinsics.checkNotNullParameter(cardContainer, "cardContainer");
        return new MsgWindowPositionAdjuster(cardContainer);
    }
}
