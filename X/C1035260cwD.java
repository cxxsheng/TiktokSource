package X;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.settings.CmtManagerSelectCmtLimit;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Set;

/* renamed from: X.0cwD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1035260cwD {
    public final View LIZ;
    public final DuxCheckBox LIZIZ;
    public final CmtModel LIZJ;

    public final boolean LIZ(DuxCheckBox duxCheckBox, Comment comment) {
        int size;
        C1046170dDo c1046170dDo;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        int size2;
        C1043750d9u c1043750d9u;
        MutableLiveData<Boolean> mutableLiveData2;
        Set<Comment> set;
        C1043750d9u c1043750d9u2;
        MutableLiveData<Boolean> mutableLiveData3;
        Set<Comment> set2;
        C1046170dDo c1046170dDo2;
        MutableLiveData<Integer> mutableLiveData4;
        int iValueOf;
        MutableLiveData<Integer> mutableLiveData5;
        Set<Comment> set3;
        boolean z = false;
        if (duxCheckBox == null || comment == null) {
            return false;
        }
        CmtModel cmtModel = this.LIZJ;
        if (cmtModel != null && (set3 = cmtModel.n) != null) {
            size = set3.size();
        } else {
            size = 0;
        }
        if (size >= CmtManagerSelectCmtLimit.LIZ() && !duxCheckBox.isChecked()) {
            DmtToast.makeNeutralToast(duxCheckBox.getContext(), duxCheckBox.getContext().getString(R.string.__res_0x7f110a00, Integer.valueOf(CmtManagerSelectCmtLimit.LIZ())), 1).show();
            return true;
        }
        CmtModel cmtModel2 = this.LIZJ;
        if (cmtModel2 == null || (c1046170dDo = cmtModel2.a) == null || (mutableLiveData = c1046170dDo.LIZIZ) == null || (value = mutableLiveData.getValue()) == null || value.intValue() != 1) {
            return false;
        }
        if (NoDoubleClickUtils.LIZ(duxCheckBox, 300L)) {
            return true;
        }
        if (!duxCheckBox.isChecked()) {
            CmtModel cmtModel3 = this.LIZJ;
            if (cmtModel3 != null) {
                cmtModel3.n.add(comment);
                User user = comment.getUser();
                if (user != null) {
                    ((ArrayList) cmtModel3.o).add(user);
                }
                C1046170dDo c1046170dDo3 = cmtModel3.a;
                if (c1046170dDo3 != null && (mutableLiveData5 = c1046170dDo3.LJIIJJI) != null) {
                    mutableLiveData5.setValue(Integer.valueOf(cmtModel3.n.size()));
                }
            }
        } else {
            CmtModel cmtModel4 = this.LIZJ;
            if (cmtModel4 != null) {
                cmtModel4.fl1(comment);
            }
        }
        CmtModel cmtModel5 = this.LIZJ;
        if (cmtModel5 != null && (c1046170dDo2 = cmtModel5.a) != null && (mutableLiveData4 = c1046170dDo2.LJIIJJI) != null) {
            Set<Comment> set4 = cmtModel5.n;
            if (set4 != null) {
                iValueOf = Integer.valueOf(set4.size());
            } else {
                iValueOf = 0;
            }
            mutableLiveData4.setValue(iValueOf);
        }
        CmtModel cmtModel6 = this.LIZJ;
        if (cmtModel6 != null && (set2 = cmtModel6.n) != null) {
            size2 = set2.size();
        } else {
            size2 = 0;
        }
        if (size2 >= CmtManagerSelectCmtLimit.LIZ()) {
            CmtModel cmtModel7 = this.LIZJ;
            if (cmtModel7 != null) {
                cmtModel7.p = true;
                C1046170dDo c1046170dDo4 = cmtModel7.a;
                if (c1046170dDo4 != null && (c1043750d9u2 = c1046170dDo4.LIZ) != null && (mutableLiveData3 = c1043750d9u2.x) != null) {
                    mutableLiveData3.setValue(Boolean.TRUE);
                }
            }
        } else {
            CmtModel cmtModel8 = this.LIZJ;
            if (cmtModel8 != null && cmtModel8.p) {
                C1046170dDo c1046170dDo5 = cmtModel8.a;
                if (c1046170dDo5 != null && (c1043750d9u = c1046170dDo5.LIZ) != null && (mutableLiveData2 = c1043750d9u.x) != null) {
                    mutableLiveData2.setValue(Boolean.TRUE);
                }
                CmtModel cmtModel9 = this.LIZJ;
                if (cmtModel9 != null) {
                    cmtModel9.p = false;
                }
            }
        }
        DuxCheckBox duxCheckBox2 = this.LIZIZ;
        if (duxCheckBox2 != null) {
            CmtModel cmtModel10 = this.LIZJ;
            if (cmtModel10 != null && (set = cmtModel10.n) != null && set.contains(comment)) {
                z = true;
            }
            duxCheckBox2.setChecked(z);
        }
        return true;
    }

    public C1035260cwD(View view, DuxCheckBox duxCheckBox, CmtModel cmtModel) {
        this.LIZ = view;
        this.LIZIZ = duxCheckBox;
        this.LIZJ = cmtModel;
        if (duxCheckBox != null) {
            duxCheckBox.setClickable(false);
        }
        int i = Constants.LIZ;
        int i2 = Constants.LJIIIZ;
        C1065250dia.LIZIZ(i2, i2, view);
    }
}
