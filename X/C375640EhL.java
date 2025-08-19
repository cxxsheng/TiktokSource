package X;

import com.ss.android.ugc.aweme.im.contactpicker.ContactPickerPageBlock;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.0EhL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C375640EhL implements InterfaceC375650EhM {
    public final MutableStateFlow a;

    @Override // X.InterfaceC375650EhM
    public final MutableStateFlow LIZ() {
        return this.a;
    }

    public C375640EhL(ContactPickerPageBlock contactPickerPageBlock) {
        this.a = StateFlowKt.MutableStateFlow(contactPickerPageBlock.u);
    }
}
