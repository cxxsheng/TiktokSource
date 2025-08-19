package X;

import Y.ASListenerS30S0100000_42;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.LinearLayout;
import android.widget.ViewSwitcher;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0BNX, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BNX extends LinearLayout {
    public ViewGroup a;
    public ViewSwitcher b;
    public RecyclerView c;
    public RecyclerView d;
    public C0BE6 e;
    public C0BE6 f;
    public boolean g;
    public boolean h;
    public C0B9U i;
    public String j;
    public HashMap<String, String> k;

    public void setCreationId(String str) {
        this.j = str;
    }

    public void setOnItemClick(C0B9U c0b9u) {
        this.i = c0b9u;
    }

    public void setOtherMobParams(HashMap<String, String> map) {
        this.k = map;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.pu.SpeedRecommendPoiView", "com_ss_android_ugc_aweme_poi_anchor_poi_publish_SpeedRecommendPoiView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C0BNX(Context context) {
        super(context, null, 0);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d29db, this, true);
        this.a = viewGroup;
        this.b = (ViewSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.t9p);
        this.c = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.t9t);
        this.d = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.t9u);
        ASListenerS30S0100000_42 aSListenerS30S0100000_42 = new ASListenerS30S0100000_42(this, 11);
        this.c.addOnScrollListener(aSListenerS30S0100000_42);
        this.d.addOnScrollListener(aSListenerS30S0100000_42);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(900L);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation2.setDuration(900L);
        this.b.setInAnimation(alphaAnimation);
        this.b.setOutAnimation(alphaAnimation2);
    }

    public final void LIZ(PoiStruct poiStruct, List<C16XU> list) {
        if (list == null) {
            return;
        }
        if (poiStruct == null) {
            Iterator<C16XU> it = list.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ = false;
            }
        } else {
            for (C16XU c16xu : list) {
                if (c16xu.LIZ.getPoiId().equals(poiStruct.getPoiId())) {
                    c16xu.LIZIZ = true;
                } else {
                    c16xu.LIZIZ = false;
                }
            }
        }
        if (this.g) {
            C0BE6 c0be6 = this.f;
            if (c0be6 != null) {
                c0be6.notifyDataSetChanged();
                return;
            }
            return;
        }
        C0BE6 c0be62 = this.e;
        if (c0be62 == null) {
            return;
        }
        c0be62.notifyDataSetChanged();
    }

    public final void LIZIZ(List list, boolean z, boolean z2) {
        C0BE6 c0be6 = this.e;
        if (c0be6 == null) {
            this.c.setLayoutManager(new WrapLinearLayoutManager(getContext(), 0));
            this.c.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0BNW
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                    int iDip2Px;
                    float fDip2Px;
                    int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                    if (childAdapterPosition == 0) {
                        iDip2Px = (int) UIUtils.dip2Px(this.a.getContext(), 16.0f);
                    } else {
                        iDip2Px = 0;
                    }
                    if (childAdapterPosition != recyclerView.getAdapter().getItemCount() - 1) {
                        fDip2Px = UIUtils.dip2Px(this.a.getContext(), 10.0f);
                    } else {
                        fDip2Px = UIUtils.dip2Px(this.a.getContext(), 16.0f);
                    }
                    rect.set(iDip2Px, 0, (int) fDip2Px, 0);
                }
            });
            C0BE6 c0be62 = new C0BE6(this.j, z, z2, list);
            c0be62.b = this.i;
            c0be62.f = this.k;
            this.c.setAdapter(c0be62);
            this.e = c0be62;
            return;
        }
        c0be6.a = list;
        c0be6.notifyDataSetChanged();
    }
}
