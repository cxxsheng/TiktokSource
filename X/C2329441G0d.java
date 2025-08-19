package X;

import com.ss.android.ugc.aweme.commerce.sdk.profile.ShopUserMessage;
import com.ss.android.ugc.aweme.commerce.sdk.profile.shopWindow.ShopWindowProfileCardEntryService;

/* renamed from: X.1G0d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2329441G0d implements InterfaceC410620Fwf {
    public final C20709615u7 a;
    public final InterfaceC2329451G0e b;

    @Override // X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC410620Fwf
    public final void onSuccess() {
        C20709615u7 c20709615u7;
        ShopUserMessage shopUserMessage;
        InterfaceC2329451G0e interfaceC2329451G0e = this.b;
        if (interfaceC2329451G0e != null && (c20709615u7 = this.a) != null && (shopUserMessage = (ShopUserMessage) c20709615u7.b) != null) {
            interfaceC2329451G0e.LIZ(shopUserMessage);
        }
    }

    public C2329441G0d(C20709615u7 c20709615u7, ShopWindowProfileCardEntryService shopWindowProfileCardEntryService) {
        this.a = c20709615u7;
        this.b = shopWindowProfileCardEntryService;
        c20709615u7.LIZ(this);
    }
}
