package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.closefriends.api.model.NotesMomentTab;

/* renamed from: X.0w75, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1772360w75 {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("Now_Camera", 1);

    public static NotesMomentTab LIZ() {
        if (!C1795780wir.LIZ().LJIIIIZZ().LJIJJ()) {
            return NotesMomentTab.TEXT;
        }
        int i = LIZ.getInt("notes_moment_tab", 0);
        NotesMomentTab notesMomentTab = NotesMomentTab.TEXT;
        if (i != notesMomentTab.getFlag()) {
            NotesMomentTab notesMomentTab2 = NotesMomentTab.AUDIO;
            if (i == notesMomentTab2.getFlag()) {
                return notesMomentTab2;
            }
        }
        return notesMomentTab;
    }
}
