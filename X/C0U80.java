package X;

import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.SwitchFrom;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0U80, reason: invalid class name */
/* loaded from: classes11.dex */
public interface C0U80 extends InterfaceC383470Ety {
    C694510R5y CK();

    void DV0();

    void I8();

    void LJJJJL(float f, boolean z);

    void Lv0(C771410U7s c771410U7s);

    ArrayList<Asset> PM();

    void Vh(C771410U7s c771410U7s, NPError nPError);

    C694510R5y W9();

    float Y4();

    void ff(C771070U6k c771070U6k);

    void gf(C771070U6k c771070U6k, ArrayList<TrackChangeInfo> arrayList);

    void hn0(Effect effect, Effect effect2, C0U8N c0u8n, SwitchFrom switchFrom);

    int j61(VEEffectFilterParam vEEffectFilterParam, Effect effect, String str, C0U8N c0u8n);

    void nk(List<String> list);

    void t9(boolean z);

    void v4(C771410U7s c771410U7s, ArrayList<TrackChangeInfo> arrayList);

    void vo0(List<? extends Asset> list);
}
