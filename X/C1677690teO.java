package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0teO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1677690teO extends C1078470e3u implements InterfaceC2178808Yt {
    public InterfaceC2178708Ys l;

    @Override // X.InterfaceC2178808Yt
    public final InterfaceC2178708Ys LIZLLL() {
        Aweme aweme;
        String enterFrom;
        Integer pageType;
        int iIntValue;
        String enterFrom2;
        Integer pageType2;
        InterfaceC2178708Ys interfaceC2178708Ys = this.l;
        if (interfaceC2178708Ys != null) {
            aweme = interfaceC2178708Ys.getAweme();
        } else {
            aweme = null;
        }
        String str = "";
        int iIntValue2 = 0;
        if (aweme == null) {
            Aweme aweme2 = this.c;
            if (aweme2 == null) {
                aweme2 = new Aweme();
            }
            InterfaceC972203kL interfaceC972203kL = this.i;
            if (interfaceC972203kL != null && (pageType2 = interfaceC972203kL.getPageType()) != null) {
                iIntValue = pageType2.intValue();
            } else {
                iIntValue = 0;
            }
            InterfaceC972203kL interfaceC972203kL2 = this.i;
            if (interfaceC972203kL2 == null || (enterFrom2 = interfaceC972203kL2.getEnterFrom()) == null) {
                enterFrom2 = "";
            }
            this.l = new C1666700tMf(aweme2, iIntValue, enterFrom2);
        }
        InterfaceC2178708Ys c1666700tMf = this.l;
        if (c1666700tMf == null) {
            Aweme aweme3 = this.c;
            if (aweme3 == null) {
                aweme3 = new Aweme();
            }
            InterfaceC972203kL interfaceC972203kL3 = this.i;
            if (interfaceC972203kL3 != null && (pageType = interfaceC972203kL3.getPageType()) != null) {
                iIntValue2 = pageType.intValue();
            }
            InterfaceC972203kL interfaceC972203kL4 = this.i;
            if (interfaceC972203kL4 != null && (enterFrom = interfaceC972203kL4.getEnterFrom()) != null) {
                str = enterFrom;
            }
            c1666700tMf = new C1666700tMf(aweme3, iIntValue2, str);
        }
        return c1666700tMf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1677690teO(AbstractC1677870teg cardHolder, InterfaceC972203kL interfaceC972203kL, InterfaceC1067450dm8 interfaceC1067450dm8) {
        super(cardHolder, interfaceC972203kL, interfaceC1067450dm8, 1024);
        Intrinsics.checkNotNullParameter(cardHolder, "cardHolder");
    }
}
