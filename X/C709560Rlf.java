package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Rlf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C709560Rlf extends AbstractViewOnClickListenerC1395280mIt {
    public final /* synthetic */ FragmentActivity f;
    public final /* synthetic */ C709790Rm2 g;
    public final /* synthetic */ VideoPublishEditModel h;
    public final /* synthetic */ int i;
    public final /* synthetic */ C1366930lZA j;

    @Override // X.AbstractViewOnClickListenerC1395280mIt
    public final void LIZ(View view) {
        C1366930lZA c1366930lZA = this.j;
        C709790Rm2 c709790Rm2 = this.g;
        c1366930lZA.getClass();
        if (c709790Rm2 != null) {
            c709790Rm2.getClass();
        }
        final MutableLiveData<Boolean> mutableLiveData = ((C709810Rm4) ViewModelProviders.of(this.f).get(C709810Rm4.class)).a;
        final FragmentActivity fragmentActivity = this.f;
        final C709790Rm2 c709790Rm22 = this.g;
        final VideoPublishEditModel videoPublishEditModel = this.h;
        final int i = this.i;
        CreativeMonitorExperiment.LJII("prop_click", new Function1() { // from class: X.0Rle
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String string;
                C709560Rlf c709560Rlf = this.a;
                MutableLiveData mutableLiveData2 = mutableLiveData;
                FragmentActivity fragmentActivity2 = fragmentActivity;
                C709790Rm2 c709790Rm23 = c709790Rm22;
                EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
                c709560Rlf.getClass();
                if (mutableLiveData2.getValue() != 0 && ((Boolean) mutableLiveData2.getValue()).booleanValue()) {
                    string = fragmentActivity2.getString(R.string.__res_0x7f1178fc);
                } else {
                    string = fragmentActivity2.getString(R.string.__res_0x7f1178fd);
                }
                eventMapBuilder.appendParam("scene_id", 1002);
                eventMapBuilder.appendParam("tab_name", string);
                c709790Rm23.getClass();
                throw null;
            }
        });
        this.g.getClass();
        throw null;
    }

    public C709560Rlf(C1366930lZA c1366930lZA, FragmentActivity fragmentActivity, C709790Rm2 c709790Rm2, VideoPublishEditModel videoPublishEditModel, int i) {
        this.j = c1366930lZA;
        this.f = fragmentActivity;
        this.g = c709790Rm2;
        this.h = videoPublishEditModel;
        this.i = i;
    }
}
