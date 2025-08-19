package X;

import android.content.Context;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPreview;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPublish;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;

/* renamed from: X.0QQe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public interface InterfaceC674290QQe {
    IFlowControlService[] LIZ(Context context);

    IFlowControlUIPublish[] LIZIZ();

    IFlowControlUIEditor[] LIZJ(ObjectContainer objectContainer, CreationData creationData);

    IFlowControlService[] LIZLLL(Context context, ObjectContainer objectContainer);

    IFlowControlUIAlbum[] LJ(Context context);

    IFlowControlUIPreview[] LJFF();
}
