package com.bytedance.android.ec.common.impl.debugtool;

import X.C0B50;
import X.C0XNL;
import X.C286480B4p;
import X.C286520B4t;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class JsonDisplayScreen extends FrameLayout {
    public static final /* synthetic */ int c = 0;
    public final Lazy a;
    public final Lazy b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public JsonDisplayScreen(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final LinearLayoutManager getTheLayoutManager() {
        return (LinearLayoutManager) this.b.getValue();
    }

    private final RecyclerView getTheRecyclerView() {
        return (RecyclerView) this.a.getValue();
    }

    public final void LIZIZ(JSONObject theJson) {
        Intrinsics.checkNotNullParameter(theJson, "theJson");
        final ArrayList arrayList = new ArrayList();
        LIZ(0, null, theJson, arrayList);
        getTheRecyclerView().setAdapter(new ListAdapter<C286520B4t, C0B50>(arrayList) { // from class: X.0B4z
            public final List<C286520B4t> b;

            @Override // androidx.recyclerview.widget.ListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.b.size();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(new DiffUtil.ItemCallback<C286520B4t>() { // from class: X.0B52
                    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                    public final boolean areContentsTheSame(C286520B4t pre, C286520B4t post) {
                        Intrinsics.checkNotNullParameter(pre, "pre");
                        Intrinsics.checkNotNullParameter(post, "post");
                        return Intrinsics.areEqual(pre, post);
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                    public final boolean areItemsTheSame(C286520B4t c286520B4t, C286520B4t c286520B4t2) {
                        C286520B4t pre = c286520B4t;
                        C286520B4t post = c286520B4t2;
                        Intrinsics.checkNotNullParameter(pre, "pre");
                        Intrinsics.checkNotNullParameter(post, "post");
                        return Intrinsics.areEqual(pre.LIZ, post.LIZ);
                    }
                });
                Intrinsics.checkNotNullParameter(arrayList, "voList");
                this.b = arrayList;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return new C0B50(new C2222508gW(context));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C0B50 holder = (C0B50) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C286520B4t jsonDisplayVO = this.b.get(i);
                holder.getClass();
                Intrinsics.checkNotNullParameter(jsonDisplayVO, "jsonDisplayVO");
                ViewGroup viewGroup = holder.a;
                Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type com.bytedance.android.ec.common.impl.debugtool.JsonDisplayItemView");
                C2222508gW c2222508gW = (C2222508gW) viewGroup;
                c2222508gW.getClass();
                int i2 = jsonDisplayVO.LIZJ;
                if (i2 > 0) {
                    String strRelease = jsonDisplayVO.LIZ;
                    int i3 = 0;
                    do {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("   ");
                        sb.append(strRelease);
                        strRelease = StringBuilderCache.release(sb);
                        i3++;
                    } while (i3 < i2);
                    c2222508gW.getTheKeyView().setText(strRelease);
                } else {
                    c2222508gW.getTheKeyView().setText(jsonDisplayVO.LIZ);
                }
                c2222508gW.getTheValueView().setText(jsonDisplayVO.LIZIZ);
            }
        });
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.deb1.JsonDisplayScreen", "com_bytedance_android_ec_common_impl_debugtool_JsonDisplayScreen_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public JsonDisplayScreen(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(context, 4));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(context, 3));
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        addView(getTheRecyclerView(), -1, -1);
        getTheRecyclerView().setLayoutManager(getTheLayoutManager());
        setPadding(DimensUtilKt.getDp(10), StatusBarUtils.getStatusBarHeight(context) + DimensUtilKt.getDp(10), DimensUtilKt.getDp(10), DimensUtilKt.getDp(10));
    }

    public static void LIZ(int i, String str, JSONObject jSONObject, List list) {
        String strRelease = "";
        for (int i2 = 0; i2 < i; i2++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append("🔽");
            strRelease = StringBuilderCache.release(sb);
        }
        if (str != null) {
            ((ArrayList) list).add(new C286520B4t(str, strRelease, i - 1));
        }
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            JSONObject jSONObjectLIZ = C286480B4p.LIZ(strOptString);
            if (jSONObjectLIZ != null) {
                LIZ(i + 1, next, jSONObjectLIZ, list);
            } else {
                Intrinsics.checkNotNull(next);
                Intrinsics.checkNotNull(strOptString);
                ((ArrayList) list).add(new C286520B4t(next, strOptString, i));
            }
        }
    }
}
