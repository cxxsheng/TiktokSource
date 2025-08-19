package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aha.util.recyclerview.SimpleItemViewBinder;
import com.bytedance.ies.ugc.aha.util.recyclerview.SimpleListAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CoverToolsExperienceOpt;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.profile.CoverTitleModificationExperiment;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xa3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855240Xa3 extends RelativeLayout {
    public final boolean a;
    public final ViewGroup b;
    public C855190XZy c;

    public final ViewGroup getTipLayout() {
        return this.b;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.pre2.pr.v.DoubleColumnView", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_preview_profile_view_DoubleColumnView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C855240Xa3(Context context) throws Throwable {
        String string;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2e56, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0k7_res_0x7f0aad27);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (CoverToolsExperienceOpt.INSTANCE.enable()) {
            string = context.getString(R.string.__res_0x7f11624c);
        } else if (((Boolean) CoverTitleModificationExperiment.LIZ.getValue()).booleanValue()) {
            string = context.getString(R.string.__res_0x7f11624b);
        } else {
            string = context.getString(R.string.__res_0x7f11624a);
        }
        textView.setText(string);
    }

    public final void LIZ(C855190XZy coverInfo) {
        Intrinsics.checkNotNullParameter(coverInfo, "coverInfo");
        this.c = coverInfo;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.recycler_view);
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(false);
            recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(recyclerView, new View.OnTouchListener() { // from class: X.0XaA
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return true;
                }
            });
            final boolean z = this.a;
            final boolean z2 = this.a;
            SimpleListAdapter simpleListAdapter = new SimpleListAdapter(MapsKt__MapsKt.mapOf(new Pair(C855270Xa6.class, new SimpleItemViewBinder<C855270Xa6, C855300Xa9>(z) { // from class: X.0Xa4
                public static final /* synthetic */ int LIZJ = 0;
                public final boolean LIZIZ;

                {
                    super(C855270Xa6.class);
                    this.LIZIZ = z;
                }

                @Override // com.bytedance.ies.ugc.aha.util.recyclerview.SimpleItemViewBinder
                public final RecyclerView.ViewHolder createViewHolder(ViewGroup parent) throws Throwable {
                    int i;
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
                    if (this.LIZIZ) {
                        i = R.layout.__res_0x7f0d1d90;
                    } else {
                        i = R.layout.__res_0x7f0d1e62;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new C855300Xa9(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                public final boolean areContentsTheSame(Object obj, Object obj2) {
                    C855270Xa6 oldItem = (C855270Xa6) obj;
                    C855270Xa6 newItem = (C855270Xa6) obj2;
                    Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                    Intrinsics.checkNotNullParameter(newItem, "newItem");
                    return Intrinsics.areEqual(oldItem.LIZ, newItem.LIZ);
                }

                @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                public final boolean areItemsTheSame(Object obj, Object obj2) {
                    C855270Xa6 oldItem = (C855270Xa6) obj;
                    C855270Xa6 newItem = (C855270Xa6) obj2;
                    Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                    Intrinsics.checkNotNullParameter(newItem, "newItem");
                    return Intrinsics.areEqual(oldItem.LIZ, newItem.LIZ);
                }

                /* JADX WARN: Code restructure failed: missing block: B:57:0x0160, code lost:
                
                    if (r0 != null) goto L24;
                 */
                /* JADX WARN: Removed duplicated region for block: B:26:0x00b1  */
                /* JADX WARN: Removed duplicated region for block: B:29:0x00ff  */
                /* JADX WARN: Removed duplicated region for block: B:45:0x013b  */
                /* JADX WARN: Removed duplicated region for block: B:53:0x0155  */
                @Override // com.bytedance.ies.ugc.aha.util.recyclerview.SimpleItemViewBinder
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void bindViewHolder(X.C855270Xa6 r10, androidx.recyclerview.widget.RecyclerView.ViewHolder r11) {
                    /*
                        Method dump skipped, instructions count: 356
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C855250Xa4.bindViewHolder(java.lang.Object, androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
                }
            }), new Pair(C855280Xa7.class, new SimpleItemViewBinder<C855280Xa7, C855290Xa8>(z2) { // from class: X.0Xa5
                public static final /* synthetic */ int LIZJ = 0;
                public final boolean LIZIZ;

                {
                    super(C855280Xa7.class);
                    this.LIZIZ = z2;
                }

                @Override // com.bytedance.ies.ugc.aha.util.recyclerview.SimpleItemViewBinder
                public final RecyclerView.ViewHolder createViewHolder(ViewGroup parent) throws Throwable {
                    int i;
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
                    if (this.LIZIZ) {
                        i = R.layout.__res_0x7f0d1d8f;
                    } else {
                        i = R.layout.__res_0x7f0d1e63;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new C855290Xa8(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                public final boolean areContentsTheSame(Object obj, Object obj2) {
                    C855280Xa7 oldItem = (C855280Xa7) obj;
                    C855280Xa7 newItem = (C855280Xa7) obj2;
                    Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                    Intrinsics.checkNotNullParameter(newItem, "newItem");
                    if (oldItem.LIZ == newItem.LIZ) {
                        return true;
                    }
                    return false;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                public final boolean areItemsTheSame(Object obj, Object obj2) {
                    C855280Xa7 oldItem = (C855280Xa7) obj;
                    C855280Xa7 newItem = (C855280Xa7) obj2;
                    Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                    Intrinsics.checkNotNullParameter(newItem, "newItem");
                    if (oldItem.LIZ == newItem.LIZ) {
                        return true;
                    }
                    return false;
                }

                @Override // com.bytedance.ies.ugc.aha.util.recyclerview.SimpleItemViewBinder
                public final void bindViewHolder(C855280Xa7 c855280Xa7, RecyclerView.ViewHolder viewHolder) {
                    C855280Xa7 model = c855280Xa7;
                    C855290Xa8 viewHolder2 = (C855290Xa8) viewHolder;
                    Intrinsics.checkNotNullParameter(model, "model");
                    Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
                    int screenWidth = (UIUtils.getScreenWidth(viewHolder2.a.getContext()) - C0SOF.LIZ(24)) / 2;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.fct);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    try {
                        if (model.LIZ) {
                            layoutParams.width = screenWidth;
                            layoutParams.height = C0SOF.LIZ(132);
                        } else {
                            layoutParams.width = screenWidth;
                            layoutParams.height = C0SOF.LIZ(234);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.edi.new4.pre2.pr.v.DoubleColumnPlaceHolderBinder", "bivhol", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            })));
            recyclerView.setAdapter(simpleListAdapter);
            ArrayList arrayList = new ArrayList();
            arrayList.add(0, new C855270Xa6(this.c));
            arrayList.add(new C855280Xa7(true));
            arrayList.add(new C855280Xa7(false));
            arrayList.add(new C855280Xa7(false));
            arrayList.add(new C855280Xa7(false));
            arrayList.add(new C855280Xa7(false));
            simpleListAdapter.submitList(CollectionsKt___CollectionsKt.toList(arrayList));
        }
    }
}
