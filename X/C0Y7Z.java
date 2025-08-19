package X;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.alading.ScrollToOpenLayout;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoAladdinCard;
import com.ss.android.ugc.aweme.discover.model.SearchHorizontalData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.xsearch.cityhorizontal.SearchHorizontalViewV2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y7Z, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y7Z extends SearchMultiVideoAladdinCard {
    public static final /* synthetic */ int s = 0;
    public final C0B3T l;

    /* renamed from: m, reason: collision with root package name */
    public int f2534m;
    public String n;
    public final C885400Yhb o;
    public boolean p;
    public List<SearchHorizontalData> q;
    public final C0Y7B r;

    @Override // X.AbstractC873540Y8n
    public final void LJI() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0129, code lost:
    
        if (r4.equals("game_horizontal_card") == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0130, code lost:
    
        if (r4.equals("challenge_horizontal_card") == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x013e, code lost:
    
        r2 = r9.r.f2523m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0142, code lost:
    
        if (r2 == null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0144, code lost:
    
        r4 = r2.get("schema");
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x014a, code lost:
    
        if (r4 == null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0154, code lost:
    
        if (android.text.TextUtils.isEmpty(r4.toString()) != false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0156, code lost:
    
        com.bytedance.router.SmartRouter.buildRoute(r9.o.itemView.getContext(), r4.toString()).open();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x016f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r9.n, "challenge_horizontal_card") == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0171, code lost:
    
        r2 = r9.r.f2523m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0175, code lost:
    
        if (r2 == null) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0177, code lost:
    
        r2 = r2.get("challenge_info");
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x017f, code lost:
    
        if ((r2 instanceof java.util.Map) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0181, code lost:
    
        r2 = (java.util.Map) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0183, code lost:
    
        if (r2 == null) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0185, code lost:
    
        r1 = r2.get("challenge_id");
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x018d, code lost:
    
        if ((r1 instanceof java.lang.String) == false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x018f, code lost:
    
        r1 = (java.lang.String) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0191, code lost:
    
        if (r1 == null) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0193, code lost:
    
        r3 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0194, code lost:
    
        r2 = new com.ss.android.ugc.aweme.search.mob.EnterTagDetailMobEvent(r9.c);
        r2.LJJLIIIJL(r9.c.LJIILLIIL);
        r2.LJJLIIIJ(r9.c.LJIILJJIL);
        r2.LJJIJIIJI(r9.c.LJII);
        r2.LJJJLZIJ("aladdin_video_slide");
        r2.LJJZ(r9.c.LJFF);
        r2.LJJI("tag_id", r3);
        r2.LJJI("process_id", java.util.UUID.randomUUID().toString());
        r2.post();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01d1, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01d2, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:?, code lost:
    
        return;
     */
    @Override // X.InterfaceC1220630hlC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Y7Z.LJII():void");
    }

    public final void LJIJJ(boolean z) {
        this.p = z;
        ScrollToOpenLayout scrollToOpenLayout = this.o.c;
        if (scrollToOpenLayout != null) {
            scrollToOpenLayout.setEnable(z);
        }
        if (z) {
            ScrollToOpenLayout scrollToOpenLayout2 = this.o.c;
            if (scrollToOpenLayout2 != null) {
                scrollToOpenLayout2.setOnScrollToEndListener(this);
            }
            TextView textView = this.a.d;
            if (textView != null) {
                textView.setText(R.string.__res_0x7f112fea);
                return;
            }
            return;
        }
        ScrollToOpenLayout scrollToOpenLayout3 = this.o.c;
        if (scrollToOpenLayout3 != null) {
            scrollToOpenLayout3.setOnScrollToEndListener(null);
        }
        TextView textView2 = this.a.d;
        if (textView2 == null) {
            return;
        }
        textView2.setText(R.string.__res_0x7f11631a);
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoAladdinCard
    public final boolean LJIILJJIL(Aweme awemeInList, Aweme awemeScrollTo) {
        Intrinsics.checkNotNullParameter(awemeInList, "awemeInList");
        Intrinsics.checkNotNullParameter(awemeScrollTo, "awemeScrollTo");
        if (TextUtils.equals(awemeInList.getAid(), awemeScrollTo.getAid())) {
            return true;
        }
        if (Intrinsics.areEqual(this.n, "poi_horizontal_card")) {
            if (!TextUtils.isEmpty(awemeScrollTo.getCollectionId()) && TextUtils.equals(awemeInList.getCollectionId(), awemeScrollTo.getCollectionId())) {
                return true;
            }
            return false;
        }
        if (Intrinsics.areEqual(this.n, "olympics_hotspots_horizontal_card") && !TextUtils.isEmpty(awemeScrollTo.getHotSpot()) && TextUtils.equals(awemeInList.getHotSpot(), awemeScrollTo.getHotSpot())) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0Y7Z(C885400Yhb viewHolder, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, SearchHorizontalViewV2 searchHorizontalViewV2, C0B3T lynxCallback) {
        super(viewHolder, interfaceC872300Y3t, c0y11);
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(lynxCallback, "lynxCallback");
        this.l = lynxCallback;
        this.f2534m = -1;
        this.o = viewHolder;
        Context context = viewHolder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C0Y7B c0y7b = new C0Y7B(context, (InterfaceC872300Y3t) LJIJ().i.getValue(), LJIJ().LIZ(), LJIIZILJ(), searchHorizontalViewV2, lynxCallback);
        c0y7b.b = c0y11;
        this.r = c0y7b;
        LJIJ().k = searchHorizontalViewV2;
        LJIJ().g = c0y7b;
    }
}
