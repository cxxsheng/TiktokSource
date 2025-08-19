package X;

import android.app.Application;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SIm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C723250SIm implements InterfaceC724620SNt {
    public final int LIZ;
    public final Application LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final List<C724500SNh> LJFF;
    public final C724500SNh LJI;
    public final ArrayList<C724500SNh> LJII;
    public final ArrayList<C724500SNh> LJIIIIZZ;

    @Override // X.InterfaceC724620SNt
    public final C724500SNh LIZIZ() {
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZ = this.LIZIZ.getString(R.string.__res_0x7f110350);
        c724510SNi.LIZJ = "video_transaction";
        return c724510SNi.LIZ();
    }

    @Override // X.InterfaceC724620SNt
    public final ArrayList<C724500SNh> LIZJ() {
        List<C724500SNh> children;
        C724500SNh[] c724500SNhArr = new C724500SNh[2];
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZ = this.LIZIZ.getString(R.string.__res_0x7f110351);
        c724510SNi.LIZJ = "cut";
        if (this.LIZ == 1) {
            ArrayList<C724500SNh> first = this.LJII;
            List<C724500SNh> second = this.LJFF;
            Intrinsics.checkNotNullParameter(first, "first");
            Intrinsics.checkNotNullParameter(second, "second");
            children = CollectionsKt___CollectionsKt.plus((Collection) first, (Iterable) second);
            Intrinsics.checkNotNull(children, "null cannot be cast to non-null type java.util.ArrayList<com.ss.ugc.android.editor.base.functions.FunctionItem>");
        } else {
            if (this.LIZJ && !this.LJ) {
                List<C724500SNh> list = this.LJFF;
                list.add(list.size() - 1, this.LJI);
            }
            children = this.LJFF;
        }
        Intrinsics.checkNotNullParameter(children, "children");
        c724510SNi.LIZLLL = children;
        c724500SNhArr[0] = c724510SNi.LIZ();
        C724510SNi c724510SNi2 = new C724510SNi();
        c724510SNi2.LIZ = this.LIZIZ.getString(R.string.__res_0x7f110336);
        c724510SNi2.LIZJ = "audio";
        ArrayList<C724500SNh> children2 = this.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(children2, "children");
        c724510SNi2.LIZLLL = children2;
        c724500SNhArr[1] = c724510SNi2.LIZ();
        return CollectionsKt__CollectionsKt.arrayListOf(c724500SNhArr);
    }

    @Override // X.InterfaceC724620SNt
    public final C724500SNh LIZ(String selectType) {
        Intrinsics.checkNotNullParameter(selectType, "selectType");
        if (Intrinsics.areEqual(selectType, "audio_selected")) {
            C724510SNi c724510SNi = new C724510SNi();
            c724510SNi.LIZJ = "audio_selected";
            ArrayList<C724500SNh> children = this.LJIIIIZZ;
            Intrinsics.checkNotNullParameter(children, "children");
            c724510SNi.LIZLLL = children;
            return c724510SNi.LIZ();
        }
        return null;
    }

    public C723250SIm(int i, Application activity, boolean z, boolean z2, boolean z3, boolean z4, CreationData creationData) {
        boolean z5;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = i;
        this.LIZIZ = activity;
        this.LIZJ = z;
        this.LIZLLL = z3;
        this.LJ = z4;
        C724510SNi c724510SNi = new C724510SNi();
        c724510SNi.LIZ = activity.getString(R.string.__res_0x7f11033e);
        Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f080345);
        c724510SNi.LIZIZ = numValueOf;
        c724510SNi.LIZJ = "video_spilt";
        C724510SNi c724510SNi2 = new C724510SNi();
        c724510SNi2.LIZ = activity.getString(R.string.__res_0x7f11033d);
        Integer numValueOf2 = Integer.valueOf(R.drawable.__res_0x7f080344);
        c724510SNi2.LIZIZ = numValueOf2;
        c724510SNi2.LIZJ = "video_normal_speed";
        C724510SNi c724510SNi3 = new C724510SNi();
        c724510SNi3.LIZ = activity.getString(R.string.__res_0x7f110352);
        Integer numValueOf3 = Integer.valueOf(R.drawable.__res_0x7f080346);
        c724510SNi3.LIZIZ = numValueOf3;
        c724510SNi3.LIZJ = "video_volume";
        C724510SNi c724510SNi4 = new C724510SNi();
        c724510SNi4.LIZ = activity.getString(R.string.__res_0x7f11033b);
        c724510SNi4.LIZIZ = Integer.valueOf(R.drawable.__res_0x7f08033f);
        c724510SNi4.LIZJ = "video_reverse";
        C724510SNi c724510SNi5 = new C724510SNi();
        c724510SNi5.LIZ = activity.getString(R.string.__res_0x7f110338);
        Integer numValueOf4 = Integer.valueOf(R.drawable.__res_0x7f080337);
        c724510SNi5.LIZIZ = numValueOf4;
        c724510SNi5.LIZJ = "video_delete";
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(c724510SNi.LIZ(), c724510SNi2.LIZ(), c724510SNi3.LIZ(), c724510SNi4.LIZ(), c724510SNi5.LIZ());
        if (creationData != null && !CreationReviewerExtKt.LJFF(creationData)) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            C724510SNi c724510SNi6 = new C724510SNi();
            c724510SNi6.LIZ = activity.getString(R.string.__res_0x7f11033c);
            c724510SNi6.LIZIZ = Integer.valueOf(R.drawable.__res_0x7f080340);
            c724510SNi6.LIZJ = "video_rotate";
            arrayListArrayListOf.add(c724510SNi6.LIZ());
        }
        if (z2) {
            ArrayList arrayList = new ArrayList();
            Iterator it = arrayListArrayListOf.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                C724500SNh c724500SNh = (C724500SNh) next;
                if (!Intrinsics.areEqual(c724500SNh.LIZLLL, "video_spilt") && !Intrinsics.areEqual(c724500SNh.LIZLLL, "video_rotate")) {
                    arrayList.add(next);
                }
            }
            arrayListArrayListOf = arrayList;
        }
        if (this.LIZLLL) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayListArrayListOf.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                C724500SNh c724500SNh2 = (C724500SNh) next2;
                if (!Intrinsics.areEqual(c724500SNh2.LIZLLL, "video_spilt") && !Intrinsics.areEqual(c724500SNh2.LIZLLL, "video_delete") && !Intrinsics.areEqual(c724500SNh2.LIZLLL, "music_sync") && !Intrinsics.areEqual(c724500SNh2.LIZLLL, "video_volume")) {
                    arrayList2.add(next2);
                }
            }
            arrayListArrayListOf = arrayList2;
        }
        this.LJFF = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayListArrayListOf);
        C724510SNi c724510SNi7 = new C724510SNi();
        c724510SNi7.LIZ = this.LIZIZ.getString(R.string.__res_0x7f112127);
        c724510SNi7.LIZIZ = Integer.valueOf(R.drawable.__res_0x7f08033e);
        c724510SNi7.LIZJ = "video_reshoot";
        this.LJI = c724510SNi7.LIZ();
        C724510SNi c724510SNi8 = new C724510SNi();
        c724510SNi8.LIZ = this.LIZIZ.getString(R.string.__res_0x7f11033a);
        c724510SNi8.LIZIZ = Integer.valueOf(R.drawable.__res_0x7f08033a);
        c724510SNi8.LIZJ = "music_sync";
        C724510SNi c724510SNi9 = new C724510SNi();
        c724510SNi9.LIZ = this.LIZIZ.getString(R.string.__res_0x7f110334);
        c724510SNi9.LIZIZ = Integer.valueOf(R.drawable.__res_0x7f080336);
        c724510SNi9.LIZJ = "video_range";
        this.LJII = CollectionsKt__CollectionsKt.arrayListOf(c724510SNi8.LIZ(), c724510SNi9.LIZ());
        C724510SNi c724510SNi10 = new C724510SNi();
        c724510SNi10.LIZ = this.LIZIZ.getString(R.string.__res_0x7f110352);
        c724510SNi10.LIZIZ = numValueOf3;
        c724510SNi10.LIZJ = "audio_volume";
        C724510SNi c724510SNi11 = new C724510SNi();
        c724510SNi11.LIZ = this.LIZIZ.getString(R.string.__res_0x7f110339);
        c724510SNi11.LIZIZ = Integer.valueOf(R.drawable.__res_0x7f080338);
        c724510SNi11.LIZJ = "audio_desalination";
        C724510SNi c724510SNi12 = new C724510SNi();
        c724510SNi12.LIZ = this.LIZIZ.getString(R.string.__res_0x7f11033e);
        c724510SNi12.LIZIZ = numValueOf;
        c724510SNi12.LIZJ = "audio_spilt";
        C724510SNi c724510SNi13 = new C724510SNi();
        c724510SNi13.LIZ = this.LIZIZ.getString(R.string.__res_0x7f11033d);
        c724510SNi13.LIZIZ = numValueOf2;
        c724510SNi13.LIZJ = "audio_speed";
        C724510SNi c724510SNi14 = new C724510SNi();
        c724510SNi14.LIZ = this.LIZIZ.getString(R.string.__res_0x7f110338);
        c724510SNi14.LIZIZ = numValueOf4;
        c724510SNi14.LIZJ = "audio_delete";
        this.LJIIIIZZ = CollectionsKt__CollectionsKt.arrayListOf(c724510SNi10.LIZ(), c724510SNi11.LIZ(), c724510SNi12.LIZ(), c724510SNi13.LIZ(), c724510SNi14.LIZ());
    }
}
