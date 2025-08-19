package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.ss.android.ugc.aweme.im.TypingLogRecord;
import com.ss.android.ugc.aweme.im.service.service.IImShareServiceKt;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.Map;

/* renamed from: X.0xz8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844310xz8 implements InterfaceC1066490dka {
    public final TypingLogRecord LIZ = new TypingLogRecord();
    public boolean LIZIZ;

    @Override // X.InterfaceC1066490dka
    public final void destroy() {
        if (!C1716830ufW.LIZ) {
            return;
        }
        this.LIZ.LIZIZ();
    }

    @Override // X.InterfaceC1066490dka
    public final void LIZIZ(DmtEditText dmtEditText) {
        if (!C1716830ufW.LIZ || dmtEditText == null) {
            return;
        }
        dmtEditText.setTextContextMenuListener(new InterfaceC1828400xZT() { // from class: X.0xz9
            @Override // X.InterfaceC1828400xZT
            public final void LIZ(boolean z) {
                if (z) {
                    this.LIZ.LIZIZ = true;
                }
            }
        });
        this.LIZ.LIZ(dmtEditText);
    }

    @Override // X.InterfaceC1066490dka
    public final void LIZ(SharePackage sharePackage) {
        if (!C1716830ufW.LIZ || sharePackage == null) {
            return;
        }
        if (this.LIZIZ) {
            IImShareServiceKt.LIZJ(sharePackage, "paste_input", ProfileManager.VERSION);
        }
        for (Map.Entry<String, String> entry : this.LIZ.LIZJ().entrySet()) {
            IImShareServiceKt.LIZ(sharePackage, entry.getKey(), entry.getValue());
        }
    }
}
