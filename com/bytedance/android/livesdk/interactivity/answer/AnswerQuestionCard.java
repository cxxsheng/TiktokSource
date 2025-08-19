package com.bytedance.android.livesdk.interactivity.answer;

import X.AbstractC1625090sHY;
import X.C1358970lMK;
import X.C1624120sFz;
import X.InterfaceC1624110sFy;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.room.api.messagewindow.constraint.CardConstraint;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class AnswerQuestionCard extends AbstractC1625090sHY {

    /* renamed from: m, reason: collision with root package name */
    public final HybridCard f6568m;
    public final MsgWindowPosition n;

    @Override // X.AbstractC1625090sHY, X.InterfaceC1625070sHW
    public final MsgWindowPosition getPosition() {
        return this.n;
    }

    @Override // X.AbstractC1625090sHY
    public final CardConstraint LJJI() {
        CardConstraint cardConstraint = new CardConstraint(-2, -2);
        cardConstraint.LIZIZ(CardConstraint.Position.TopLeft);
        return cardConstraint;
    }

    @Override // X.AbstractC1625090sHY, com.bytedance.android.livesdkapi.interact.IAbsCardWindow
    public final void dismissWindow() {
        this.f6568m.release();
        dismiss();
    }

    @Override // X.InterfaceC1625070sHW
    public final InterfaceC1624110sFy<?, ?> content() {
        C1624120sFz c1624120sFz = InterfaceC1624110sFy.LIZ;
        ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(this, 477);
        c1624120sFz.getClass();
        return new C1358970lMK(aLambdaS916S0100000_32);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerQuestionCard(HybridCard contentView, DataCenter dataCenter, Object cardType) {
        super(dataCenter, cardType, 1);
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        this.f6568m = contentView;
        this.n = MsgWindowPosition.TOP_LEFT;
    }
}
