package X;

import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateIdRequest;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* renamed from: X.0U7e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public interface InterfaceC771270U7e extends InterfaceC383470Ety {
    void FL0(Function3<? super String, ? super Long, ? super Long, Unit> function3);

    void Ij0(CKGenericTemplateIdRequest cKGenericTemplateIdRequest, HashMap map, C0UCU c0ucu);

    void Jc0(CKGenericTemplateModel cKGenericTemplateModel);

    void Jp0(CKGenericTemplateModel cKGenericTemplateModel);

    void LJJJJL(float f, boolean z);

    CKGenericTemplateModel O91();

    void Vh(C771410U7s c771410U7s, NPError nPError);

    void Vh1(InterfaceC771100U6n interfaceC771100U6n);

    void cR(CKGenericTemplateModel cKGenericTemplateModel, C0UCP c0ucp);

    void ff(C771070U6k c771070U6k);

    void fl(CKGenericTemplateModel cKGenericTemplateModel, InterfaceC771000U6d interfaceC771000U6d, GenericTemplate genericTemplate);

    void gf(C771070U6k c771070U6k, ArrayList<TrackChangeInfo> arrayList);

    void v4(C771410U7s c771410U7s, ArrayList<TrackChangeInfo> arrayList);

    NPApplyTarget xQ();
}
