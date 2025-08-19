package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U6x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C771200U6x implements InterfaceC771450U7w {
    public final MutableLiveData<C0U6B> LIZ;

    @Override // X.InterfaceC771450U7w
    public final boolean LJI(C0U6I config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return true;
    }

    @Override // X.InterfaceC771450U7w
    public final AbstractC771170U6u getScene() {
        return new AbstractC771170U6u() { // from class: X.0U75
        };
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZIZ(C771070U6k config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    public C771200U6x(MutableLiveData<C0U6B> currentTemplateEvent) {
        Intrinsics.checkNotNullParameter(currentTemplateEvent, "currentTemplateEvent");
        this.LIZ = currentTemplateEvent;
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZ(C771410U7s config) {
        InterfaceC741680SwN interfaceC741680SwN;
        Intrinsics.checkNotNullParameter(config, "config");
        C771150U6s.LIZ(this, "beforeApply", config.LIZLLL.LIZJ, "template_state_live_data");
        MutableLiveData<C0U6B> mutableLiveData = this.LIZ;
        GenericTemplate genericTemplate = config.LIZJ;
        C771160U6t c771160U6t = config.LJ;
        if (c771160U6t != null) {
            interfaceC741680SwN = c771160U6t.LJFF;
        } else {
            interfaceC741680SwN = null;
        }
        C0U6I c0u6i = config.LIZLLL;
        mutableLiveData.setValue(new C0U6B(genericTemplate, interfaceC741680SwN, c0u6i.LIZIZ, c0u6i.LIZJ));
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZLLL(C771410U7s c771410U7s, TaskStatus taskStatus) {
        C429880Gmd.LIZ(c771410U7s, taskStatus);
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZJ(C771410U7s config, ArrayList<TrackChangeInfo> arrayList) {
        InterfaceC741680SwN interfaceC741680SwN;
        Intrinsics.checkNotNullParameter(config, "config");
        MutableLiveData<C0U6B> mutableLiveData = this.LIZ;
        GenericTemplate genericTemplate = config.LIZJ;
        C771160U6t c771160U6t = config.LJ;
        if (c771160U6t != null) {
            interfaceC741680SwN = c771160U6t.LJFF;
        } else {
            interfaceC741680SwN = null;
        }
        C0U6I c0u6i = config.LIZLLL;
        mutableLiveData.setValue(new C0U6B(genericTemplate, interfaceC741680SwN, c0u6i.LIZIZ, c0u6i.LIZJ));
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LJFF(C771070U6k config, ArrayList<TrackChangeInfo> arrayList) {
        InterfaceC741680SwN interfaceC741680SwN;
        Intrinsics.checkNotNullParameter(config, "config");
        MutableLiveData<C0U6B> mutableLiveData = this.LIZ;
        C771160U6t c771160U6t = config.LIZLLL;
        if (c771160U6t != null) {
            interfaceC741680SwN = c771160U6t.LJFF;
        } else {
            interfaceC741680SwN = null;
        }
        C0U6I c0u6i = config.LIZJ;
        mutableLiveData.setValue(new C0U6B(null, interfaceC741680SwN, c0u6i.LIZIZ, c0u6i.LIZJ));
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LJ(C771410U7s config, NPError nPError) {
        Integer numValueOf;
        String msg;
        InterfaceC741680SwN interfaceC741680SwN;
        Intrinsics.checkNotNullParameter(config, "config");
        C0U6Y c0u6y = config.LIZLLL.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code : ");
        if (nPError != null) {
            numValueOf = Integer.valueOf(nPError.getCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" msg : ");
        if (nPError != null) {
            msg = nPError.getMsg();
        } else {
            msg = null;
        }
        sb.append(msg);
        C771150U6s.LIZ(this, "applyFail", c0u6y, StringBuilderCache.release(sb));
        MutableLiveData<C0U6B> mutableLiveData = this.LIZ;
        C771160U6t c771160U6t = config.LJ;
        if (c771160U6t != null) {
            interfaceC741680SwN = c771160U6t.LJFF;
        } else {
            interfaceC741680SwN = null;
        }
        C0U6I c0u6i = config.LIZLLL;
        mutableLiveData.setValue(new C0U6B(null, interfaceC741680SwN, c0u6i.LIZIZ, c0u6i.LIZJ));
    }
}
