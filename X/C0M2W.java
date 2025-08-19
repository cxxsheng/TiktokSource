package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M2W, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M2W extends C0M2X {
    public final int LIZLLL = 1;
    public final int LJ = 25;
    public final C1749090vVY LJFF = new InterfaceC1838620xpx() { // from class: X.0vVY
        @Override // X.InterfaceC1838620xpx
        public final C2072607xR LIZ() {
            return new C2072607xR();
        }

        @Override // X.InterfaceC1838620xpx
        public final void LIZJ(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
        }

        @Override // X.InterfaceC1838620xpx
        public final List<C1749060vVV> LIZLLL(C1842120xvb model) {
            Conversation conversation;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(model, "model");
            Object obj = model.LIZJ;
            if (!(obj instanceof Conversation) || (conversation = (Conversation) obj) == null || (numValueOf = Integer.valueOf(ConversationExtKt.LLLF(conversation).getConversationMemberCount())) == null || numValueOf.intValue() == 0) {
                return null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append('(');
            sb.append(numValueOf);
            sb.append(')');
            return CollectionsKt__CollectionsJVMKt.listOf(new C1749060vVV(this.LIZ.LIZLLL, StringBuilderCache.release(sb)));
        }

        @Override // X.InterfaceC1838620xpx
        public final void LIZIZ(C1842120xvb c1842120xvb, ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
        }

        @Override // X.InterfaceC1838620xpx
        public final View LJ(Context context, C1749060vVV tagData, C1842120xvb model) {
            String str;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(tagData, "tagData");
            Intrinsics.checkNotNullParameter(model, "model");
            TextView textView = new TextView(context);
            TextViewCompat.setTextAppearance(textView, R.style.__res_0x7f1208ad);
            Object obj = tagData.LIZIZ;
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            textView.setText(str);
            return textView;
        }

        @Override // X.InterfaceC1838620xpx
        public final void LJFF(View tagView, C1749060vVV tagData, C1842120xvb model) {
            TextView textView;
            Intrinsics.checkNotNullParameter(tagView, "tagView");
            Intrinsics.checkNotNullParameter(tagData, "tagData");
            Intrinsics.checkNotNullParameter(model, "model");
            String str = null;
            if ((tagView instanceof TextView) && (textView = (TextView) tagView) != null) {
                Object obj = tagData.LIZIZ;
                if (obj instanceof String) {
                    str = (String) obj;
                }
                textView.setText(str);
            }
        }
    };

    @Override // X.AbstractC555800LkF, X.C0MRD
    public final InterfaceC1838620xpx LIZ() {
        return this.LJFF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    @Override // X.AbstractC555800LkF
    public final void LJIILIIL(C1842120xvb model) {
        ?? EmptyList;
        Context context;
        InterfaceC555920LkR interfaceC555920LkRLIZ;
        List<C1842120xvb> listLIZ;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC1838040xp1 interfaceC1838040xp1 = this.LIZ;
        if (interfaceC1838040xp1 != null && (interfaceC555920LkRLIZ = interfaceC1838040xp1.LIZ()) != null && (listLIZ = interfaceC555920LkRLIZ.LIZ()) != null) {
            EmptyList = new ArrayList();
            for (Object obj : listLIZ) {
                if (obj instanceof C1842120xvb) {
                    EmptyList.add(obj);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (EmptyList.size() >= this.LJ && !model.LJ) {
            InterfaceC1838040xp1 interfaceC1838040xp12 = this.LIZ;
            if (interfaceC1838040xp12 != null && (context = interfaceC1838040xp12.context()) != null) {
                DuxToast.showText(context, C1740710vI2.LIZJ().getString(R.string.__res_0x7f11443c, Integer.valueOf(this.LJ)));
                return;
            }
            return;
        }
        super.LJIILIIL(model);
    }
}
