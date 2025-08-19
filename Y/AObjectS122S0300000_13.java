package Y;

import X.C1699130uCy;
import android.view.View;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.button.DuxRightIconButton;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.mix.service.IMixInternalService;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes6.dex */
public class AObjectS122S0300000_13 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final void onChanged$0(AObjectS122S0300000_13 aObjectS122S0300000_13, Object obj) {
        int i;
        int i2;
        MixStruct mixStruct = (MixStruct) obj;
        View view = (View) aObjectS122S0300000_13.l0;
        int i3 = 0;
        if (C1699130uCy.LJJIIZI(mixStruct)) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        DuxButton duxButton = (DuxButton) aObjectS122S0300000_13.l1;
        if (C1699130uCy.LJJIIJZLJL(mixStruct)) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        duxButton.setVisibility(i2);
        View view2 = (View) aObjectS122S0300000_13.l2;
        if (!C1699130uCy.LJJIIZI(mixStruct) && !C1699130uCy.LJJIIJZLJL(mixStruct)) {
            i3 = 8;
        }
        view2.setVisibility(i3);
    }

    public static final void onChanged$1(AObjectS122S0300000_13 aObjectS122S0300000_13, Object obj) {
        Integer numValueOf;
        MixStruct mixStruct = (MixStruct) obj;
        List list = (List) aObjectS122S0300000_13.l0;
        if (mixStruct != null) {
            numValueOf = Integer.valueOf(mixStruct.mixType);
        } else {
            numValueOf = null;
        }
        if (CollectionsKt___CollectionsKt.contains(list, numValueOf)) {
            DuxRightIconButton duxRightIconButton = (DuxRightIconButton) aObjectS122S0300000_13.l1;
            if (duxRightIconButton != null) {
                duxRightIconButton.setVisibility(0);
            }
            ((DuxRightIconButton) aObjectS122S0300000_13.l1).setText(((IMixInternalService) aObjectS122S0300000_13.l2).LIZIZ(mixStruct));
            return;
        }
        DuxRightIconButton duxRightIconButton2 = (DuxRightIconButton) aObjectS122S0300000_13.l1;
        if (duxRightIconButton2 == null) {
            return;
        }
        duxRightIconButton2.setVisibility(8);
    }

    public AObjectS122S0300000_13(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
