package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eEQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1084990eEQ {
    public final Bundle LIZ;
    public final Aweme LIZIZ;
    public final SharePackage LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final int LJIILJJIL;
    public final boolean LJIILL;

    public C1084990eEQ(C1085000eER c1085000eER) {
        String str;
        String str2;
        this.LIZLLL = "";
        this.LJ = "";
        this.LJFF = "";
        this.LJI = "";
        this.LJII = "";
        this.LJIIIIZZ = "";
        this.LJIIIZ = "";
        this.LJIIJ = "";
        this.LJIIJJI = "";
        this.LJIIL = "";
        this.LJIILIIL = "";
        this.LJIILJJIL = -1;
        this.LIZIZ = c1085000eER.LIZ;
        Bundle bundle = c1085000eER.LIZIZ;
        this.LIZ = bundle;
        this.LIZJ = c1085000eER.LIZJ;
        this.LIZLLL = c1085000eER.LIZLLL;
        if (bundle.get("circle_name") == null) {
            str = "";
        } else {
            Object obj = bundle.get("circle_name");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            str = (String) obj;
        }
        this.LJ = str;
        if (bundle.get("sub_page") == null) {
            str2 = "";
        } else {
            Object obj2 = bundle.get("sub_page");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            str2 = (String) obj2;
        }
        this.LJFF = str2;
        this.LJI = c1085000eER.LJ;
        this.LJII = c1085000eER.LJFF;
        this.LJIIIIZZ = c1085000eER.LJI;
        String string = bundle.getString("event_type", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.LJIIIZ = string;
        String string2 = bundle.getString("tab_name", "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.LJIIJ = string2;
        String string3 = bundle.getString("creation_id", "");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.LJIIJJI = string3;
        Intrinsics.checkNotNullExpressionValue(bundle.getString("from_group_id", ""), "getString(...)");
        String string4 = bundle.getString("tracker_data", "");
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        this.LJIIL = string4;
        String string5 = bundle.getString("share_panel_type", "type_common");
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        this.LJIILIIL = string5;
        this.LJIILJJIL = bundle.getInt("is_landscape_first", 0);
        this.LJIILL = bundle.getInt("screen_orientation", 0) == 1;
        bundle.getInt("from_index");
        bundle.getInt("current_index");
        bundle.getInt("from_index");
        bundle.getBoolean("is_auto_play_next_video");
    }
}
