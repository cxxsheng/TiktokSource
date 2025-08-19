package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.search.mob.ShotPanelMobEvent;
import com.ss.android.ugc.aweme.search.ui.RoundSmartImageView;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.share.SharePanelConfig;
import com.ss.android.ugc.aweme.search.vision.share.holder.ShareViewHolder;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hDG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1199590hDG extends LinearLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public C439201gZ d;
    public PhotoEnterModel e;
    public InterfaceC1199710hDS f;

    private final C1199630hDK getAdapter() {
        return (C1199630hDK) this.c.getValue();
    }

    private final RoundSmartImageView getImage() {
        return (RoundSmartImageView) this.a.getValue();
    }

    private final RecyclerView getRecycler() {
        return (RecyclerView) this.b.getValue();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.sha.SharePanelView", "com_ss_android_ugc_aweme_search_vision_share_SharePanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1199590hDG(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1015));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1016));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(901));
        int iLIZ = (int) C938603ev.LIZ(6);
        setOrientation(1);
        setPadding(iLIZ, iLIZ, iLIZ, iLIZ);
        setBackgroundResource(R.drawable.__res_0x7f084ba4);
        LinearLayout.inflate(context, R.layout.__res_0x7f0d27d4, this);
    }

    public final void LIZ(PhotoEnterModel photoEnterModel, InterfaceC1199710hDS interfaceC1199710hDS) {
        String searchEntrance;
        Object next;
        int size;
        String searchEntrance2;
        List<C021K> listLIZIZ;
        String shotFilePath;
        ViewGroup.LayoutParams layoutParams;
        List<C021K> listLIZIZ2;
        C0UX9.LIZ.put(1, new InterfaceC1199660hDN() { // from class: X.0hDL
            @Override // X.InterfaceC1199660hDN
            public final ShareViewHolder LIZ(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i = ShareViewHolder.i;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d27d2, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new ShareViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        });
        this.e = photoEnterModel;
        this.f = interfaceC1199710hDS;
        String searchEnterFrom = null;
        if (photoEnterModel != null) {
            searchEntrance = photoEnterModel.getSearchEntrance();
        } else {
            searchEntrance = null;
        }
        SharePanelConfig.LIZ.getClass();
        Iterator it = ((Set) SharePanelConfig.LIZJ.getValue()).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C439201gZ) next).LIZ(), searchEntrance)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C439201gZ c439201gZ = (C439201gZ) next;
        this.d = c439201gZ;
        if (c439201gZ != null && (listLIZIZ2 = c439201gZ.LIZIZ()) != null) {
            size = listLIZIZ2.size();
        } else {
            size = 0;
        }
        RoundSmartImageView image = getImage();
        if (image != null) {
            image.setRadius((int) C938603ev.LIZ(8));
        }
        if (size > 0) {
            if (size == 1 && (layoutParams = getImage().getLayoutParams()) != null) {
                layoutParams.height = (int) C938603ev.LIZ(144);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getImage(), layoutParams);
            }
            PhotoEnterModel photoEnterModel2 = this.e;
            if (photoEnterModel2 != null && (shotFilePath = photoEnterModel2.getShotFilePath()) != null) {
                UrlModel urlModelLIZIZ = C526720KeR.LIZIZ(shotFilePath);
                if (getImage() != null) {
                    C1199240hCh c1199240hCh = new C1199240hCh(getImage());
                    c1199240hCh.LIZIZ = urlModelLIZIZ;
                    c1199240hCh.LIZJ = getImage().getWidth();
                    c1199240hCh.LIZLLL = getImage().getHeight();
                    C1217850hgi.LIZLLL(c1199240hCh);
                }
            }
        }
        C1199630hDK adapter = getAdapter();
        if (adapter != null) {
            adapter.a = this.e;
        }
        C1199630hDK adapter2 = getAdapter();
        if (adapter2 != null) {
            adapter2.b = this.f;
        }
        RecyclerView recycler = getRecycler();
        if (recycler != null) {
            recycler.setAdapter(getAdapter());
        }
        C439201gZ c439201gZ2 = this.d;
        if (c439201gZ2 != null && (listLIZIZ = c439201gZ2.LIZIZ()) != null) {
            C1199630hDK adapter3 = getAdapter();
            adapter3.getClass();
            if (true ^ listLIZIZ.isEmpty()) {
                ((ArrayList) adapter3.c).clear();
                ((ArrayList) adapter3.c).addAll(listLIZIZ);
                adapter3.notifyDataSetChanged();
            }
        }
        ShotPanelMobEvent shotPanelMobEvent = new ShotPanelMobEvent("ecom_screen_shot_panel_show");
        if (photoEnterModel != null) {
            searchEntrance2 = photoEnterModel.getSearchEntrance();
        } else {
            searchEntrance2 = null;
        }
        shotPanelMobEvent.LJJI("search_entrance", searchEntrance2);
        if (photoEnterModel != null) {
            searchEnterFrom = photoEnterModel.getSearchEnterFrom();
        }
        shotPanelMobEvent.LJJIJIIJI(searchEnterFrom);
        shotPanelMobEvent.post();
    }
}
