package Y;

import X.C1441240nV1;
import X.C1441490nVQ;
import X.C1621630sBy;
import X.InterfaceC1441250nV2;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.live.broadcast.preview.AnchorVideoResolutionImpl;
import com.bytedance.android.live.broadcast.widget.PickResolutionWidget;
import com.bytedance.android.livesdk.announcement.AnnouncementSettingDialog2;
import com.bytedance.android.livesdk.announcement.AnnouncementViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class AObjectS85S0200000_30 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
        }
    }

    public static final void onChanged$1(AObjectS85S0200000_30 aObjectS85S0200000_30, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((Function1) aObjectS85S0200000_30.l0).invoke(((AnnouncementViewModel) aObjectS85S0200000_30.l1).o.getValue());
        }
    }

    public static final void onChanged$0(AObjectS85S0200000_30 aObjectS85S0200000_30, Object obj) {
        Boolean boolValueOf;
        String str = (String) obj;
        AnchorVideoResolutionImpl anchorVideoResolutionImpl = (AnchorVideoResolutionImpl) aObjectS85S0200000_30.l0;
        if (anchorVideoResolutionImpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current selected resolution is ");
            sb.append(str);
            sb.append(" ; isEnable : ");
            AnchorVideoResolutionImpl anchorVideoResolutionImpl2 = (AnchorVideoResolutionImpl) aObjectS85S0200000_30.l0;
            if (anchorVideoResolutionImpl2 != null) {
                boolValueOf = Boolean.valueOf(anchorVideoResolutionImpl2.enable());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            anchorVideoResolutionImpl.LJ(StringBuilderCache.release(sb));
        }
        C1441490nVQ c1441490nVQ = ((PickResolutionWidget) aObjectS85S0200000_30.l1).j;
        if (c1441490nVQ != null) {
            c1441490nVQ.LJIIJ(str, false);
        }
        C1441490nVQ c1441490nVQ2 = ((PickResolutionWidget) aObjectS85S0200000_30.l1).j;
        if (c1441490nVQ2 != null) {
            c1441490nVQ2.LJIIL(null, PickResolutionWidget.uh(str), null, false);
        }
    }

    public static final void onChanged$3(AObjectS85S0200000_30 aObjectS85S0200000_30, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 1) {
                ((InterfaceC1441250nV2) aObjectS85S0200000_30.l0).onLoading();
            } else if (num.intValue() == 3) {
                ((InterfaceC1441250nV2) aObjectS85S0200000_30.l0).LIZ((List) ((C1441240nV1) aObjectS85S0200000_30.l1).a.getValue(), ((C1441240nV1) aObjectS85S0200000_30.l1).b);
            } else {
                if (num.intValue() != 2) {
                    return;
                }
                ((InterfaceC1441250nV2) aObjectS85S0200000_30.l0).onError(((C1441240nV1) aObjectS85S0200000_30.l1).d);
            }
        }
    }

    public static final void onChanged$2(AObjectS85S0200000_30 aObjectS85S0200000_30, Object obj) {
        boolean zAreEqual = Intrinsics.areEqual(obj, Boolean.TRUE);
        int i = R.string.__res_0x7f118fac;
        if (zAreEqual) {
            View view_$_findCachedViewById = ((AnnouncementSettingDialog2) aObjectS85S0200000_30.l0)._$_findCachedViewById(R.id.qdl);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setBackground(((AnnouncementSettingDialog2) aObjectS85S0200000_30.l0).getSubmitBtnBackground());
            }
            TextView textView = (TextView) ((AnnouncementSettingDialog2) aObjectS85S0200000_30.l0)._$_findCachedViewById(R.id.qdl);
            if (textView != null) {
                if (!((AnnouncementViewModel) aObjectS85S0200000_30.l1).v) {
                    i = R.string.__res_0x7f118fad;
                }
                textView.setText(C1621630sBy.LJJIII(i));
            }
            TextView textView2 = (TextView) ((AnnouncementSettingDialog2) aObjectS85S0200000_30.l0)._$_findCachedViewById(R.id.qdl);
            if (textView2 != null) {
                textView2.setTextColor(((AnnouncementSettingDialog2) aObjectS85S0200000_30.l0).getSubmitBtnTextColor());
            }
            if (((AnnouncementSettingDialog2) aObjectS85S0200000_30.l0).isEnableSavePublishVideo()) {
                if (((AnnouncementSettingDialog2) aObjectS85S0200000_30.l0).isPublishVideoBan()) {
                    ((AnnouncementSettingDialog2) aObjectS85S0200000_30.l0)._$_findCachedViewById(R.id.qdq).setBackground(((AnnouncementSettingDialog2) aObjectS85S0200000_30.l0).getThemeInfo().LJIL);
                    ((TextView) ((AnnouncementSettingDialog2) aObjectS85S0200000_30.l0)._$_findCachedViewById(R.id.qdq)).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062312));
                    return;
                } else {
                    ((AnnouncementSettingDialog2) aObjectS85S0200000_30.l0)._$_findCachedViewById(R.id.qdq).setBackground(((AnnouncementSettingDialog2) aObjectS85S0200000_30.l0).getThemeInfo().LJIIIZ);
                    ((TextView) ((AnnouncementSettingDialog2) aObjectS85S0200000_30.l0)._$_findCachedViewById(R.id.qdq)).setTextColor(((AnnouncementSettingDialog2) aObjectS85S0200000_30.l0).getThemeInfo().LJIIJ);
                    return;
                }
            }
            return;
        }
        View view_$_findCachedViewById2 = ((AnnouncementSettingDialog2) aObjectS85S0200000_30.l0)._$_findCachedViewById(R.id.qdl);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setBackground(((AnnouncementSettingDialog2) aObjectS85S0200000_30.l0).getThemeInfo().LJIL);
        }
        TextView textView3 = (TextView) ((AnnouncementSettingDialog2) aObjectS85S0200000_30.l0)._$_findCachedViewById(R.id.qdl);
        if (textView3 != null) {
            textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f118fac));
        }
        TextView textView4 = (TextView) ((AnnouncementSettingDialog2) aObjectS85S0200000_30.l0)._$_findCachedViewById(R.id.qdl);
        if (textView4 != null) {
            textView4.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062312));
        }
        if (!((AnnouncementSettingDialog2) aObjectS85S0200000_30.l0).isEnableSavePublishVideo()) {
            return;
        }
        ((AnnouncementSettingDialog2) aObjectS85S0200000_30.l0)._$_findCachedViewById(R.id.qdq).setBackground(((AnnouncementSettingDialog2) aObjectS85S0200000_30.l0).getThemeInfo().LJIL);
        ((TextView) ((AnnouncementSettingDialog2) aObjectS85S0200000_30.l0)._$_findCachedViewById(R.id.qdq)).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062312));
    }

    public AObjectS85S0200000_30(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
