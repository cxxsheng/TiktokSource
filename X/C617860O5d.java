package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS36S2100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.0O5d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617860O5d extends ConstraintLayout {
    public final C617950O5m a;
    public final boolean b;
    public final boolean c;
    public final String d;
    public final long e;
    public final View f;
    public final SimpleDraweeView g;
    public final DuxTextView h;
    public final ExpandableListView i;
    public final RecyclerView j;
    public final View k;
    public final List<String> l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, C05N6> f1901m;
    public String n;
    public int o;
    public String p;
    public int q;
    public String r;

    private final String getResultMob() {
        Integer numLIZIZ;
        Integer numLJIIIIZZ;
        C617950O5m c617950O5m = this.a;
        boolean z = false;
        if (c617950O5m != null && (numLJIIIIZZ = c617950O5m.LJIIIIZZ()) != null && numLJIIIIZZ.intValue() == 0) {
            z = true;
        }
        C617950O5m c617950O5m2 = this.a;
        if (c617950O5m2 != null) {
            numLIZIZ = c617950O5m2.LIZIZ();
        } else {
            numLIZIZ = null;
        }
        if (!z) {
            return "fail";
        }
        if (numLIZIZ != null) {
            if (numLIZIZ.intValue() == 0) {
                return "average";
            }
            if (numLIZIZ.intValue() == 1) {
                return "low";
            }
            return "high";
        }
        return "high";
    }

    public final void setImageWithPath(String path) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
        Intrinsics.checkNotNullParameter(path, "path");
        if (new File(path).exists() && (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(path)) != null) {
            this.g.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
        }
    }

    public final void setImageWithUri(String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (uri.length() > 0) {
            this.g.setImageURI(uri);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.dia1.pa.DiagnoseResultPoorPanel", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_diagnose_panel_DiagnoseResultPoorPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setExpandableListViewHeight(ExpandableListView expandableListView) {
        ExpandableListAdapter expandableListAdapter = expandableListView.getExpandableListAdapter();
        if (expandableListAdapter == null) {
            return;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.i.getMeasuredWidth(), Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int groupCount = expandableListAdapter.getGroupCount();
        int measuredHeight = 0;
        for (int i = 0; i < groupCount; i++) {
            View groupView = expandableListAdapter.getGroupView(i, false, null, this.i);
            groupView.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            measuredHeight += groupView.getMeasuredHeight();
            if (this.i.isGroupExpanded(i)) {
                int childrenCount = expandableListAdapter.getChildrenCount(i);
                for (int i2 = 0; i2 < childrenCount; i2++) {
                    View childView = expandableListAdapter.getChildView(i, i2, false, null, this.i);
                    childView.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredHeight += childView.getMeasuredHeight();
                }
            }
        }
        int dividerHeight = measuredHeight + (this.i.getDividerHeight() * (expandableListAdapter.getGroupCount() - 1)) + this.i.getPaddingTop() + this.i.getPaddingBottom();
        ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
        layoutParams.height = dividerHeight;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.i, layoutParams);
        this.i.requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C617860O5d(Context context, C617950O5m c617950O5m, boolean z, boolean z2, String str, long j, List imageUrls) {
        Drawable drawable;
        String strLIZIZ;
        String strLIZ;
        LinkedHashMap linkedHashMap;
        Integer numValueOf;
        List<String> arrayList;
        String str2;
        int size;
        List<C617870O5e> listLJI;
        List<C617870O5e> listLJI2;
        Set setKeySet;
        List<C617870O5e> listLJI3;
        List<C617870O5e> listLJI4;
        String strLIZ2;
        Uri uri;
        String strLIZIZ2;
        C0O5V c0o5vLIZLLL;
        C0O5V c0o5vLIZLLL2;
        String strLJ;
        String strLIZ3;
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageUrls, "imageUrls");
        String strJoinToString$default = null;
        this.a = c617950O5m;
        this.b = z;
        this.c = z2;
        this.d = str;
        this.e = j;
        this.n = "";
        this.p = "";
        this.r = "";
        ViewGroup.inflate(context, R.layout.__res_0x7f0d0aac, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fbm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fbq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.i = (ExpandableListView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fbk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3).setText((c617950O5m == null || (strLIZ3 = c617950O5m.LIZ()) == null) ? "" : strLIZ3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fbl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.j = recyclerView;
        recyclerView.setAdapter(new C0O5W(context, imageUrls, z));
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(recyclerView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0NPd
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                GridLayoutManager gridLayoutManager;
                int i;
                RecyclerView.Adapter adapter = this.a.j.getAdapter();
                if (adapter == null) {
                    return;
                }
                RecyclerView.LayoutManager layoutManager = this.a.j.getLayoutManager();
                if ((layoutManager instanceof GridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null) {
                    C617860O5d c617860O5d = this.a;
                    int spanCount = gridLayoutManager.getSpanCount();
                    int itemCount = adapter.getItemCount();
                    if (itemCount % spanCount == 0) {
                        i = itemCount / spanCount;
                    } else {
                        i = (itemCount / spanCount) + 1;
                    }
                    if (itemCount > 0) {
                        RecyclerView.ViewHolder viewHolderCreateViewHolder = adapter.createViewHolder(c617860O5d.j, adapter.getItemViewType(0));
                        Intrinsics.checkNotNullExpressionValue(viewHolderCreateViewHolder, "createViewHolder(...)");
                        adapter.onBindViewHolder(viewHolderCreateViewHolder, 0);
                        View itemView = viewHolderCreateViewHolder.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        itemView.measure(View.MeasureSpec.makeMeasureSpec(c617860O5d.j.getWidth() / spanCount, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                        int measuredHeight = (itemView.getMeasuredHeight() * i) + c617860O5d.j.getPaddingTop() + c617860O5d.j.getPaddingBottom();
                        RecyclerView recyclerView2 = c617860O5d.j;
                        ViewGroup.LayoutParams layoutParams = recyclerView2.getLayoutParams();
                        layoutParams.height = measuredHeight;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView2, layoutParams);
                        c617860O5d.j.requestLayout();
                    }
                }
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bk_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fbd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.g = simpleDraweeView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fbe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        if (z) {
            drawable = context.getDrawable(R.drawable.__res_0x7f08417d);
        } else {
            drawable = context.getDrawable(R.drawable.__res_0x7f08417e);
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setBackground(drawable);
        if (z) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 124, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 94, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 124, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 164, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (z) {
            simpleDraweeView.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 120, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            simpleDraweeView.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 90, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            simpleDraweeView.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 120, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            simpleDraweeView.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, BalanceExecutionNormalLow.ID, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        simpleDraweeView.getHierarchy().setRoundingParams(RoundingParams.fromCornersRadius(4.0f));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fbn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        textView.setTypeface(C04G0.LIZIZ(context));
        textView.setText((c617950O5m == null || (strLJ = c617950O5m.LJ()) == null) ? "" : strLJ);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fbo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        if (c617950O5m != null && (c0o5vLIZLLL2 = c617950O5m.LIZLLL()) != null) {
            strLIZIZ = c0o5vLIZLLL2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        textView2.setText(strLIZIZ);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fbp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        if (c617950O5m != null && (c0o5vLIZLLL = c617950O5m.LIZLLL()) != null) {
            strLIZ = c0o5vLIZLLL.LIZ();
        } else {
            strLIZ = null;
        }
        textView3.setText(strLIZ);
        if (c617950O5m != null && (listLJI4 = c617950O5m.LJI()) != null) {
            linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJI4, 10)), 16));
            for (C617870O5e c617870O5e : listLJI4) {
                String strLIZ4 = c617870O5e.LIZ();
                strLIZ4 = strLIZ4 == null ? "" : strLIZ4;
                String strLIZLLL = c617870O5e.LIZLLL();
                strLIZLLL = strLIZLLL == null ? "" : strLIZLLL;
                if (this.b) {
                    C617880O5f c617880O5fLIZJ = c617870O5e.LIZJ();
                    if (c617880O5fLIZJ != null) {
                        strLIZIZ2 = c617880O5fLIZJ.LIZIZ();
                    } else {
                        strLIZIZ2 = null;
                    }
                    uri = Uri.parse(strLIZIZ2);
                } else {
                    C617880O5f c617880O5fLIZJ2 = c617870O5e.LIZJ();
                    if (c617880O5fLIZJ2 != null) {
                        strLIZ2 = c617880O5fLIZJ2.LIZ();
                    } else {
                        strLIZ2 = null;
                    }
                    uri = Uri.parse(strLIZ2);
                }
                Pair pair = TuplesKt.to(strLIZ4, new C05N6(strLIZLLL, uri));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
        } else {
            linkedHashMap = null;
        }
        this.f1901m = linkedHashMap;
        DuxTextView duxTextView = this.h;
        StringBuilder sb = StringBuilderCache.get();
        sb.append((char) 20849);
        C617950O5m c617950O5m2 = this.a;
        if (c617950O5m2 != null && (listLJI3 = c617950O5m2.LJI()) != null) {
            numValueOf = Integer.valueOf(listLJI3.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append((char) 39033);
        duxTextView.setText(StringBuilderCache.release(sb));
        if (linkedHashMap != null && (setKeySet = linkedHashMap.keySet()) != null) {
            arrayList = new ArrayList<>(setKeySet);
        } else {
            arrayList = null;
        }
        this.l = arrayList;
        this.i.setAdapter(new C05N5(context, arrayList == null ? CollectionsKt__CollectionsKt.emptyList() : arrayList, linkedHashMap, this.b, this.i));
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0O5g
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C617860O5d c617860O5d = this.a;
                c617860O5d.setExpandableListViewHeight(c617860O5d.i);
            }
        });
        if (this.b) {
            str2 = "portrait";
        } else {
            str2 = "landscape";
        }
        this.n = str2;
        this.o = !this.c ? 1 : 0;
        this.p = getResultMob();
        C617950O5m c617950O5m3 = this.a;
        if (c617950O5m3 != null && (listLJI2 = c617950O5m3.LJI()) != null) {
            size = listLJI2.size();
        } else {
            size = 0;
        }
        this.q = size;
        C617950O5m c617950O5m4 = this.a;
        if (c617950O5m4 != null && (listLJI = c617950O5m4.LJI()) != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = listLJI.iterator();
            while (it.hasNext()) {
                String strLIZIZ3 = ((C617870O5e) it.next()).LIZIZ();
                if (strLIZIZ3 != null) {
                    arrayList2.add(strLIZIZ3);
                }
            }
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        this.r = String.valueOf(strJoinToString$default);
        this.i.setOnGroupExpandListener(new ExpandableListView.OnGroupExpandListener() { // from class: X.0O5i
            @Override // android.widget.ExpandableListView.OnGroupExpandListener
            public final void onGroupExpand(int i) {
                String strLIZIZ4;
                List<C617870O5e> listLJI5;
                C617870O5e c617870O5e2;
                this.LIZ.i.setDividerHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                C617950O5m c617950O5m5 = this.LIZ.a;
                if (c617950O5m5 == null || (listLJI5 = c617950O5m5.LJI()) == null || (c617870O5e2 = (C617870O5e) CollectionsKt___CollectionsKt.getOrNull(listLJI5, i)) == null || (strLIZIZ4 = c617870O5e2.LIZIZ()) == null) {
                    strLIZIZ4 = "";
                }
                C617860O5d c617860O5d = this.LIZ;
                CreativeMonitorExperiment.LJII("cover_detect_popup_click", new ALambdaS36S2100000_14(c617860O5d, c617860O5d.d, strLIZIZ4, 4));
                final C617860O5d c617860O5d2 = this.LIZ;
                TimonTransmit.android_view_View_post(c617860O5d2, new Runnable() { // from class: X.0O5h
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C617860O5d c617860O5d3 = c617860O5d2;
                        c617860O5d3.setExpandableListViewHeight(c617860O5d3.i);
                    }
                });
            }
        });
        this.i.setOnGroupCollapseListener(new ExpandableListView.OnGroupCollapseListener() { // from class: X.0O5j
            @Override // android.widget.ExpandableListView.OnGroupCollapseListener
            public final void onGroupCollapse(int i) {
                String strLIZIZ4;
                List<C617870O5e> listLJI5;
                C617870O5e c617870O5e2;
                this.LIZ.i.setDividerHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                C617950O5m c617950O5m5 = this.LIZ.a;
                if (c617950O5m5 == null || (listLJI5 = c617950O5m5.LJI()) == null || (c617870O5e2 = (C617870O5e) CollectionsKt___CollectionsKt.getOrNull(listLJI5, i)) == null || (strLIZIZ4 = c617870O5e2.LIZIZ()) == null) {
                    strLIZIZ4 = "";
                }
                C617860O5d c617860O5d = this.LIZ;
                CreativeMonitorExperiment.LJII("cover_detect_popup_click", new ALambdaS36S2100000_14(c617860O5d, c617860O5d.d, strLIZIZ4, 4));
                final C617860O5d c617860O5d2 = this.LIZ;
                TimonTransmit.android_view_View_post(c617860O5d2, new Runnable() { // from class: X.0O5k
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C617860O5d c617860O5d3 = c617860O5d2;
                        c617860O5d3.setExpandableListViewHeight(c617860O5d3.i);
                    }
                });
            }
        });
    }
}
