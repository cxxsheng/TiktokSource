package X;

import android.content.Context;
import com.ss.android.ugc.aweme.port.internal.InfiniSaveLocalType;
import com.ss.android.ugc.aweme.port.internal.Task;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;

/* renamed from: X.0KeE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC526590KeE {
    Task LIZ(Context context, int i, String str, VideoPublishEditModel videoPublishEditModel, C526620KeH c526620KeH);

    Task<CreationData, String> LIZIZ(Context context, String str, CreationData creationData, InfiniSaveLocalType infiniSaveLocalType, boolean z, InterfaceC526530Ke8<CreationData, String> interfaceC526530Ke8);
}
