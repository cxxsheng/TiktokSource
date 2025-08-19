package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.picker.LOCATION;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vWg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1749790vWg extends C1749830vWk {
    public final Function1<IMConversation, Unit> LJ;
    public final C1749850vWm LJFF;
    public final C1749100vVZ LJI;
    public final C1749110vVa LJII;

    @Override // X.C1749830vWk, X.C0MRD
    public final InterfaceC1838620xpx LIZ() {
        return this.LJI;
    }

    @Override // X.C1749830vWk, X.C0MRD
    public final InterfaceC1838610xpw LIZIZ() {
        return this.LJFF;
    }

    @Override // X.C1749830vWk, X.C0MRD
    public final InterfaceC1838620xpx LJ() {
        return this.LJII;
    }

    @Override // X.C0MR9
    public final C1840270xsc LJII() {
        return new C1840270xsc(LOCATION.TOP, Integer.valueOf(R.color.TextSecondary), true, false, null, 226);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0vWm] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0vVZ] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0vVa] */
    public C1749790vWg(Function1<? super IMConversation, Unit> onCellClick) {
        Intrinsics.checkNotNullParameter(onCellClick, "onCellClick");
        this.LJ = onCellClick;
        this.LJFF = new C1843510xxq() { // from class: X.0vWm
            @Override // X.C1843510xxq, X.InterfaceC1838610xpw
            public final InterfaceC1749950vWw LIZLLL() {
                final C1749790vWg c1749790vWg = this.LIZJ;
                return new InterfaceC1749950vWw() { // from class: X.0vWi
                    @Override // X.InterfaceC1749950vWw
                    public final C1749150vVe LIZIZ(C1842120xvb model) {
                        Intrinsics.checkNotNullParameter(model, "model");
                        return new C1749150vVe(true);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC1749950vWw
                    public final void LIZ(View view, C1842120xvb model) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(model, "model");
                        Function1<IMConversation, Unit> function1 = c1749790vWg.LJ;
                        Object obj = model.LIZJ;
                        if (!(obj instanceof IMConversation)) {
                            obj = null;
                        }
                        function1.invoke(obj);
                    }
                };
            }

            {
                super(false);
            }
        };
        this.LJI = new InterfaceC1838620xpx() { // from class: X.0vVZ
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
                IMConversation iMConversation;
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(model, "model");
                Object obj = model.LIZJ;
                if (!(obj instanceof IMConversation) || (iMConversation = (IMConversation) obj) == null || (numValueOf = Integer.valueOf(iMConversation.getConversationMemberCount())) == null || numValueOf.intValue() == 0) {
                    return null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append('(');
                sb.append(numValueOf);
                sb.append(')');
                return CollectionsKt__CollectionsJVMKt.listOf(new C1749060vVV(2, StringBuilderCache.release(sb)));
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
        this.LJII = new InterfaceC1838620xpx() { // from class: X.0vVa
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
                IMConversation iMConversation;
                Intrinsics.checkNotNullParameter(model, "model");
                Object obj = model.LIZJ;
                String groupLimitDetail = null;
                if ((obj instanceof IMConversation) && (iMConversation = (IMConversation) obj) != null) {
                    groupLimitDetail = iMConversation.getGroupLimitDetail();
                }
                return CollectionsKt__CollectionsJVMKt.listOf(new C1749060vVV(1, groupLimitDetail));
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
                Object obj = tagData.LIZIZ;
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                textView.setText(str);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060187));
                textView.setTextSize(14.0f);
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
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0MR9
    public final void LJIIJ(View view, C1842120xvb model) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(model, "model");
        IMModuleTag iMModuleTag = IMModuleTag.CONTACT_PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublicGroup panel onCellClick ");
        sb.append(model.LIZJ);
        IMConversation iMConversation = null;
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Function1<IMConversation, Unit> function1 = this.LJ;
        Object obj = model.LIZJ;
        if (obj instanceof IMConversation) {
            iMConversation = obj;
        }
        function1.invoke(iMConversation);
    }
}
