package Y;

import X.C0V3D;
import X.C0VEY;
import X.C0VEZ;
import X.C792840Uwh;
import X.C792850Uwi;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VisualSpeechParagraph;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstractSections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class AObjectS124S0300000_19 implements Observer {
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

    public static final void onChanged$0(AObjectS124S0300000_19 aObjectS124S0300000_19, Object obj) {
        String aid;
        C0V3D c0v3d = (C0V3D) obj;
        String str = c0v3d.LIZ;
        Aweme aweme = (Aweme) aObjectS124S0300000_19.l0;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid) && c0v3d.LIZIZ == 1) {
            int size = ((List) aObjectS124S0300000_19.l1).size();
            for (int i = 0; i < size; i++) {
                VideoAbstractSections videoAbstractSections = (VideoAbstractSections) ((List) aObjectS124S0300000_19.l1).get(i);
                if (c0v3d.LIZJ >= videoAbstractSections.getJumpTime() && c0v3d.LIZJ < videoAbstractSections.getEndTime()) {
                    Integer value = ((C0VEZ) aObjectS124S0300000_19.l2).f.getValue();
                    if (value == null || value.intValue() != i) {
                        ((C0VEZ) aObjectS124S0300000_19.l2).f.setValue(Integer.valueOf(i));
                        C0VEZ c0vez = (C0VEZ) aObjectS124S0300000_19.l2;
                        C792850Uwi c792850Uwi = c0vez.g;
                        if (c792850Uwi != null && c792850Uwi.d) {
                            c792850Uwi.d = false;
                            return;
                        }
                        RecyclerView recyclerView = c0vez.j;
                        if (recyclerView == null) {
                            return;
                        }
                        recyclerView.smoothScrollToPosition(i);
                        return;
                    }
                    return;
                }
            }
            Integer value2 = ((C0VEZ) aObjectS124S0300000_19.l2).f.getValue();
            if (value2 != null && value2.intValue() == -1) {
                return;
            }
            ((C0VEZ) aObjectS124S0300000_19.l2).f.setValue(-1);
        }
    }

    public static final void onChanged$1(AObjectS124S0300000_19 aObjectS124S0300000_19, Object obj) {
        String aid;
        C0V3D c0v3d = (C0V3D) obj;
        String str = c0v3d.LIZ;
        Aweme aweme = (Aweme) aObjectS124S0300000_19.l0;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid) && c0v3d.LIZIZ == 1) {
            int size = ((List) aObjectS124S0300000_19.l1).size();
            for (int i = 0; i < size; i++) {
                VisualSpeechParagraph visualSpeechParagraph = (VisualSpeechParagraph) ((List) aObjectS124S0300000_19.l1).get(i);
                if (c0v3d.LIZJ >= visualSpeechParagraph.getStartTime() && c0v3d.LIZJ < visualSpeechParagraph.getEndTime()) {
                    Integer value = ((C0VEY) aObjectS124S0300000_19.l2).f.getValue();
                    if (value == null || value.intValue() != i) {
                        ((C0VEY) aObjectS124S0300000_19.l2).f.setValue(Integer.valueOf(i));
                        C0VEY c0vey = (C0VEY) aObjectS124S0300000_19.l2;
                        C792840Uwh c792840Uwh = c0vey.g;
                        if (c792840Uwh != null && c792840Uwh.b) {
                            c792840Uwh.b = false;
                            return;
                        }
                        RecyclerView recyclerView = c0vey.h;
                        if (recyclerView == null) {
                            return;
                        }
                        recyclerView.smoothScrollToPosition(i);
                        return;
                    }
                    return;
                }
            }
            Integer value2 = ((C0VEY) aObjectS124S0300000_19.l2).f.getValue();
            if (value2 != null && value2.intValue() == -1) {
                return;
            }
            ((C0VEY) aObjectS124S0300000_19.l2).f.setValue(-1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObjectS124S0300000_19(Object obj, Aweme aweme, List<VideoAbstractSections> list, C0VEZ c0vez) {
        this.$t = c0vez;
        this.l0 = obj;
        this.l1 = aweme;
        this.l2 = list;
    }
}
