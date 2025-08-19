package Y;

import X.C1353740lDt;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.toolbar.ToolbarSceneV3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class AObjectS55S0400000_29 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$0(AObjectS55S0400000_29 aObjectS55S0400000_29, Object obj) {
        float fFloatValue;
        int i;
        Float f;
        Float f2;
        Float f3 = (Float) obj;
        if (!Intrinsics.areEqual(((AbsToolbarItemConfiguration) aObjectS55S0400000_29.l0).LJJIJIL(), C1353740lDt.q)) {
            ((AbsToolbarItemConfiguration) aObjectS55S0400000_29.l0).getClass();
            TextView textView = (TextView) aObjectS55S0400000_29.l1;
            float fFloatValue2 = f3.floatValue();
            MutableLiveData mutableLiveDataX00 = ((ToolbarSceneV3) aObjectS55S0400000_29.l2).f.x00(((AbsToolbarItemConfiguration) aObjectS55S0400000_29.l0).LJJIJIL());
            float fFloatValue3 = 1.0f;
            if (mutableLiveDataX00 != null && (f2 = (Float) mutableLiveDataX00.getValue()) != null) {
                fFloatValue = f2.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            textView.setAlpha(fFloatValue2 * fFloatValue);
            View view = (View) aObjectS55S0400000_29.l3;
            float fFloatValue4 = f3.floatValue();
            MutableLiveData mutableLiveDataX002 = ((ToolbarSceneV3) aObjectS55S0400000_29.l2).f.x00(((AbsToolbarItemConfiguration) aObjectS55S0400000_29.l0).LJJIJIL());
            if (mutableLiveDataX002 != null && (f = (Float) mutableLiveDataX002.getValue()) != null) {
                fFloatValue3 = f.floatValue();
            }
            view.setAlpha(fFloatValue4 * fFloatValue3);
            TextView textView2 = (TextView) aObjectS55S0400000_29.l1;
            if (textView2.getAlpha() <= 0.0f) {
                i = 8;
            } else {
                i = 0;
            }
            textView2.setVisibility(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$1(AObjectS55S0400000_29 aObjectS55S0400000_29, Object obj) {
        float fFloatValue;
        float fFloatValue2;
        int i;
        Float f;
        Float f2;
        Float f3 = (Float) obj;
        if (!Intrinsics.areEqual(((AbsToolbarItemConfiguration) aObjectS55S0400000_29.l0).LJJIJIL(), C1353740lDt.q)) {
            ((AbsToolbarItemConfiguration) aObjectS55S0400000_29.l0).getClass();
            TextView textView = (TextView) aObjectS55S0400000_29.l1;
            float fFloatValue3 = f3.floatValue();
            MutableLiveData mutableLiveDataIn0 = ((ToolbarSceneV3) aObjectS55S0400000_29.l2).f.in0(((AbsToolbarItemConfiguration) aObjectS55S0400000_29.l0).LJJIJIL());
            if (mutableLiveDataIn0 != null && (f2 = (Float) mutableLiveDataIn0.getValue()) != null) {
                fFloatValue = f2.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            textView.setAlpha(fFloatValue3 * fFloatValue);
            View view = (View) aObjectS55S0400000_29.l3;
            float fFloatValue4 = f3.floatValue();
            MutableLiveData mutableLiveDataIn02 = ((ToolbarSceneV3) aObjectS55S0400000_29.l2).f.in0(((AbsToolbarItemConfiguration) aObjectS55S0400000_29.l0).LJJIJIL());
            if (mutableLiveDataIn02 != null && (f = (Float) mutableLiveDataIn02.getValue()) != null) {
                fFloatValue2 = f.floatValue();
            } else {
                fFloatValue2 = 0.0f;
            }
            view.setAlpha(fFloatValue4 * fFloatValue2);
            TextView textView2 = (TextView) aObjectS55S0400000_29.l1;
            if (textView2.getAlpha() <= 0.0f) {
                i = 8;
            } else {
                i = 0;
            }
            textView2.setVisibility(i);
        }
    }

    public AObjectS55S0400000_29(AbsToolbarItemConfiguration absToolbarItemConfiguration, TextView textView, ToolbarSceneV3 toolbarSceneV3, View view, int i) {
        this.$t = i;
        this.l0 = absToolbarItemConfiguration;
        this.l1 = textView;
        this.l2 = toolbarSceneV3;
        this.l3 = view;
    }
}
