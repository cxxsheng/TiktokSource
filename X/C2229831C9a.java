package X;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1C9a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2229831C9a extends NotificationCompat.Style {
    public final List<C2229841C9b> LJ = new ArrayList();
    public final List<C2229841C9b> LJFF = new ArrayList();
    public C2229851C9c LJI;
    public CharSequence LJII;
    public Boolean LJIIIIZZ;

    @Override // androidx.core.app.NotificationCompat.Style
    public final String LJII() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public C2229831C9a() {
    }

    public C2229831C9a(int i) {
        C2229881C9f c2229881C9f = new C2229881C9f();
        c2229881C9f.LIZ = "";
        this.LJI = new C2229851C9c(c2229881C9f);
    }

    @Override // androidx.core.app.NotificationCompat.Style
    public final void LIZLLL(Bundle bundle) {
        super.LIZLLL(bundle);
        bundle.remove("android.messagingStyleUser");
        bundle.remove("android.selfDisplayName");
        bundle.remove("android.conversationTitle");
        bundle.remove("android.hiddenConversationTitle");
        bundle.remove("android.messages");
        bundle.remove("android.messages.historic");
        bundle.remove("android.isGroupConversation");
    }

    @Override // androidx.core.app.NotificationCompat.Style
    public final void LIZ(Bundle bundle) {
        super.LIZ(bundle);
        bundle.putCharSequence("android.selfDisplayName", this.LJI.LIZ);
        bundle.putBundle("android.messagingStyleUser", this.LJI.LIZIZ());
        bundle.putCharSequence("android.hiddenConversationTitle", this.LJII);
        if (this.LJII != null && this.LJIIIIZZ.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.LJII);
        }
        if (!((ArrayList) this.LJ).isEmpty()) {
            bundle.putParcelableArray("android.messages", C2229841C9b.LIZ(this.LJ));
        }
        if (!((ArrayList) this.LJFF).isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", C2229841C9b.LIZ(this.LJFF));
        }
        Boolean bool = this.LJIIIIZZ;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    @Override // androidx.core.app.NotificationCompat.Style
    public final void LJIIJJI(Bundle bundle) {
        super.LJIIJJI(bundle);
        ((ArrayList) this.LJ).clear();
        if (bundle.containsKey("android.messagingStyleUser")) {
            this.LJI = C2229851C9c.LIZ(bundle.getBundle("android.messagingStyleUser"));
        } else {
            C2229881C9f c2229881C9f = new C2229881C9f();
            c2229881C9f.LIZ = bundle.getString("android.selfDisplayName");
            this.LJI = new C2229851C9c(c2229881C9f);
        }
        CharSequence charSequence = bundle.getCharSequence("android.conversationTitle");
        this.LJII = charSequence;
        if (charSequence == null) {
            this.LJII = bundle.getCharSequence("android.hiddenConversationTitle");
        }
        Parcelable[] parcelableArray = bundle.getParcelableArray("android.messages");
        if (parcelableArray != null) {
            ((ArrayList) this.LJ).addAll(C2229841C9b.LIZIZ(parcelableArray));
        }
        Parcelable[] parcelableArray2 = bundle.getParcelableArray("android.messages.historic");
        if (parcelableArray2 != null) {
            ((ArrayList) this.LJFF).addAll(C2229841C9b.LIZIZ(parcelableArray2));
        }
        if (bundle.containsKey("android.isGroupConversation")) {
            this.LJIIIIZZ = Boolean.valueOf(bundle.getBoolean("android.isGroupConversation"));
        }
    }

    public final CharSequence LJIIL(C2229841C9b c2229841C9b) {
        CharSequence charSequence;
        C1CN7 c1cn7 = C1CN9.LIZLLL;
        C1CN9 c1cn9LIZ = new C1CAN().LIZ();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        C2229851C9c c2229851C9c = c2229841C9b.LIZJ;
        CharSequence charSequence2 = "";
        if (c2229851C9c == null) {
            charSequence = "";
        } else {
            charSequence = c2229851C9c.LIZ;
        }
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        int color = ViewCompat.MEASURED_STATE_MASK;
        if (zIsEmpty) {
            charSequence = this.LJI.LIZ;
            if (this.LIZ.getColor() != 0) {
                color = this.LIZ.getColor();
            }
        }
        CharSequence charSequenceLIZJ = c1cn9LIZ.LIZJ(charSequence, c1cn9LIZ.LIZJ);
        spannableStringBuilder.append(charSequenceLIZJ);
        spannableStringBuilder.setSpan(new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(color), null), spannableStringBuilder.length() - ((SpannableStringBuilder) charSequenceLIZJ).length(), spannableStringBuilder.length(), 33);
        CharSequence charSequence3 = c2229841C9b.LIZ;
        if (charSequence3 != null) {
            charSequence2 = charSequence3;
        }
        spannableStringBuilder.append((CharSequence) "  ").append(c1cn9LIZ.LIZJ(charSequence2, c1cn9LIZ.LIZJ));
        return spannableStringBuilder;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0159  */
    @Override // androidx.core.app.NotificationCompat.Style
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.InterfaceC460120HuJ r9) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2229831C9a.LIZIZ(X.0HuJ):void");
    }
}
