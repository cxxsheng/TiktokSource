package X;

import Y.ACListenerS7S0101000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ExpandableListView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.05N5, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05N5 extends BaseExpandableListAdapter {
    public final Context LIZ;
    public final List<String> LIZIZ;
    public final Map<String, C05N6> LIZJ;
    public final boolean LIZLLL;
    public final ExpandableListView LJ;

    @Override // android.widget.ExpandableListAdapter
    public final long getChildId(int i, int i2) {
        return i2;
    }

    @Override // android.widget.ExpandableListAdapter
    public final int getChildrenCount(int i) {
        return 1;
    }

    @Override // android.widget.ExpandableListAdapter
    public final long getGroupId(int i) {
        return i;
    }

    @Override // android.widget.ExpandableListAdapter
    public final boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.ExpandableListAdapter
    public final boolean isChildSelectable(int i, int i2) {
        return false;
    }

    @Override // android.widget.ExpandableListAdapter
    public final int getGroupCount() {
        return this.LIZIZ.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public final Object getGroup(int i) {
        if (i >= 0 && i < this.LIZIZ.size()) {
            return this.LIZIZ.get(i);
        }
        return "";
    }

    public final C05N6 LIZ(int i) {
        C05N6 c05n6;
        if (i >= 0 && i < this.LIZIZ.size()) {
            Map<String, C05N6> map = this.LIZJ;
            if (map == null || (c05n6 = map.get(this.LIZIZ.get(i))) == null) {
                return new C05N6(0);
            }
            return c05n6;
        }
        return new C05N6(0);
    }

    @Override // android.widget.ExpandableListAdapter
    public final /* bridge */ /* synthetic */ Object getChild(int i, int i2) {
        return LIZ(i);
    }

    @Override // android.widget.ExpandableListAdapter
    public final View getGroupView(int i, boolean z, View view, ViewGroup viewGroup) throws Throwable {
        String str;
        C05N8 c05n8;
        int i2;
        if (i >= 0 && i < this.LIZIZ.size()) {
            str = this.LIZIZ.get(i);
        } else {
            str = "";
        }
        if (view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d1dfc, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(view, "inflate(...)");
            c05n8 = new C05N8(view);
            view.setTag(c05n8);
        } else {
            Object tag = view.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.adapter.PoorExpandableListViewAdapter.GroupViewHolder");
            c05n8 = (C05N8) tag;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j___res_0x7f0a45a9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (z) {
            i2 = R.drawable.__res_0x7f082ac2;
        } else {
            i2 = R.drawable.__res_0x7f082ac0;
        }
        appCompatImageView.setImageResource(i2);
        c05n8.LIZ.setText(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS7S0101000_2(i, this, 71));
        return view;
    }

    public C05N5(Context context, List<String> titleList, Map<String, C05N6> map, boolean z, ExpandableListView expandableListView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(titleList, "titleList");
        Intrinsics.checkNotNullParameter(expandableListView, "expandableListView");
        this.LIZ = context;
        this.LIZIZ = titleList;
        this.LIZJ = map;
        this.LIZLLL = z;
        this.LJ = expandableListView;
    }

    @Override // android.widget.ExpandableListAdapter
    public final View getChildView(int i, int i2, boolean z, View view, ViewGroup viewGroup) throws Throwable {
        C05N7 c05n7;
        C05N6 c05n6LIZ = LIZ(i);
        if (view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d1dfb, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(view, "inflate(...)");
            c05n7 = new C05N7(view);
            view.setTag(c05n7);
        } else {
            Object tag = view.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.adapter.PoorExpandableListViewAdapter.ChildViewHolder");
            c05n7 = (C05N7) tag;
        }
        c05n7.LIZ.setText(c05n6LIZ.LIZ);
        SimpleDraweeView simpleDraweeView = c05n7.LIZIZ;
        if (this.LIZLLL) {
            simpleDraweeView.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 239, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            simpleDraweeView.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 130, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            simpleDraweeView.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 261, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            simpleDraweeView.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 88, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        simpleDraweeView.setImageURI(c05n6LIZ.LIZIZ);
        return view;
    }
}
