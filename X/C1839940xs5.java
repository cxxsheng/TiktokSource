package X;

import android.content.Context;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.SelectionPanelMaxSelectCountSettings;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.PickerTitleTagRender;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xs5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1839940xs5 extends AbstractC555800LkF implements InterfaceC1840020xsD {
    public final SharePackage LIZJ;
    public final Boolean LIZLLL;
    public final int LJ = 4;
    public final PickerTitleTagRender LJFF;

    @Override // X.AbstractC555800LkF, X.C0MRD
    public final InterfaceC1838620xpx LIZ() {
        return this.LJFF;
    }

    @Override // X.C0MR9
    public final int LJIIIIZZ() {
        return this.LJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    @Override // X.InterfaceC1840020xsD
    public final List<IMContact> LIZJ() {
        ?? EmptyList;
        InterfaceC555920LkR interfaceC555920LkRLIZ;
        List<C1842120xvb> listLIZ;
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
        ArrayList arrayList = new ArrayList();
        Iterator it = EmptyList.iterator();
        while (it.hasNext()) {
            Object obj2 = ((C1842120xvb) it.next()).LIZJ;
            if (obj2 != null) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (next instanceof IMContact) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    @Override // X.AbstractC555800LkF
    public final void LJIILIIL(C1842120xvb model) {
        ?? EmptyList;
        Context context;
        List<C1842120xvb> listLIZ;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC1838040xp1 interfaceC1838040xp1 = this.LIZ;
        if (interfaceC1838040xp1 == null) {
            return;
        }
        InterfaceC555920LkR interfaceC555920LkRLIZ = interfaceC1838040xp1.LIZ();
        if (interfaceC555920LkRLIZ != null && (listLIZ = interfaceC555920LkRLIZ.LIZ()) != null) {
            EmptyList = new ArrayList();
            for (Object obj : listLIZ) {
                if (obj instanceof C1842120xvb) {
                    EmptyList.add(obj);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (EmptyList.size() + 1 > SelectionPanelMaxSelectCountSettings.LIZ()) {
            InterfaceC1838040xp1 interfaceC1838040xp12 = this.LIZ;
            if (interfaceC1838040xp12 != null && (context = interfaceC1838040xp12.context()) != null) {
                DuxToast.showText(context, C1740710vI2.LIZJ().getString(R.string.__res_0x7f1149f6, Integer.valueOf(SelectionPanelMaxSelectCountSettings.LIZ())));
                return;
            }
            return;
        }
        if (!model.LJ) {
            SharePackage sharePackage = this.LIZJ;
            Object obj2 = model.LIZJ;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMContact");
            C1839930xs4.LJIIIZ((IMContact) obj2, sharePackage, "vertical_recent_chat", true ^ Intrinsics.areEqual(this.LIZLLL, Boolean.TRUE));
        }
        super.LJIILIIL(model);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c6  */
    @Override // X.C0MR9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(int r13, X.C1842120xvb r14) {
        /*
            r12 = this;
            r2 = 0
            if (r14 == 0) goto Lcc
            java.lang.Object r6 = r14.LIZJ
        L5:
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.im.service.model.IMContact
            if (r0 == 0) goto L7c
            com.ss.android.ugc.aweme.im.service.model.IMContact r6 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r6
            if (r6 == 0) goto L7c
            java.lang.String r0 = X.C1848800y6N.LIZ
            java.lang.Integer r5 = java.lang.Integer.valueOf(r13)
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            com.im.platform.aweme.ug.IShareAbility r1 = r0.getShare()
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r12.LIZJ
            com.ss.android.ugc.aweme.feed.model.Aweme r7 = r1.extractAwemeFromSharePackage(r0)
            r8 = 0
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r12.LIZJ
            if (r0 == 0) goto Lc9
            android.os.Bundle r1 = r0.getExtras()
            if (r1 == 0) goto Lc9
            java.lang.String r0 = "enter_from"
            java.lang.String r9 = r1.getString(r0)
        L30:
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r12.LIZJ
            if (r0 == 0) goto L42
            android.os.Bundle r1 = r0.getExtras()
            if (r1 == 0) goto L42
            java.lang.String r0 = "enter_method"
            java.lang.String r10 = r1.getString(r0)
            if (r10 != 0) goto L44
        L42:
            java.lang.String r10 = "click_share_button"
        L44:
            r0 = 2
            kotlin.Pair[] r3 = new kotlin.Pair[r0]
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r1 = "show_type"
            java.lang.String r0 = "vertical_recent_chat"
            r4.<init>(r1, r0)
            r3[r8] = r4
            kotlin.Pair r1 = new kotlin.Pair
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r12.LIZJ
            if (r0 == 0) goto L65
            java.lang.String r4 = r0.getItemType()
            if (r4 == 0) goto L65
            int r0 = r4.hashCode()
            switch(r0) {
                case -1724877616: goto L7d;
                case -1106436609: goto L88;
                case 102340: goto L91;
                case 3322092: goto L9c;
                case 93227207: goto La7;
                case 401060824: goto Lb2;
                case 1801713807: goto Lbd;
                default: goto L65;
            }
        L65:
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r12.LIZJ
            if (r0 == 0) goto L6d
            java.lang.String r2 = r0.getItemType()
        L6d:
            java.lang.String r0 = "share_content_type"
            r1.<init>(r0, r2)
            r0 = 1
            r3[r0] = r1
            java.util.HashMap r11 = kotlin.collections.MapsKt.hashMapOf(r3)
            X.C1848800y6N.LJLJL(r5, r6, r7, r8, r9, r10, r11)
        L7c:
            return
        L7d:
            java.lang.String r0 = "share_by_single"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L65
            java.lang.String r2 = "single_forward"
            goto L6d
        L88:
            java.lang.String r0 = "comment_share"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto Lc6
            goto L65
        L91:
            java.lang.String r0 = "gif"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L65
            java.lang.String r2 = "emoji"
            goto L6d
        L9c:
            java.lang.String r0 = "live"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L65
            java.lang.String r2 = "live_card"
            goto L6d
        La7:
            java.lang.String r0 = "aweme"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L65
            java.lang.String r2 = "share_video"
            goto L6d
        Lb2:
            java.lang.String r0 = "share_merge"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L65
            java.lang.String r2 = "combine_forward"
            goto L6d
        Lbd:
            java.lang.String r0 = "hotspot_comment_share"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto Lc6
            goto L65
        Lc6:
            java.lang.String r2 = "share_comment"
            goto L6d
        Lc9:
            r9 = r2
            goto L30
        Lcc:
            r6 = r2
            goto L5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1839940xs5.LJIIJJI(int, X.0xvb):void");
    }

    public C1839940xs5(SharePackage sharePackage, Boolean bool, boolean z) {
        this.LIZJ = sharePackage;
        this.LIZLLL = bool;
        this.LJFF = new PickerTitleTagRender("more_share", z);
    }
}
