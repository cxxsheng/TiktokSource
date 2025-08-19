package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.SettingsFileMessageConfig;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mcq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576690Mcq extends C577040MdP<FileContent> {
    @Override // X.C577040MdP, X.C0MXR
    public final Object LIZLLL() {
        FileContent fileContent = (FileContent) super.LIZLLL();
        if (fileContent != null) {
            Message message = this.LIZ;
            Intrinsics.checkNotNullParameter(message, "<this>");
            fileContent.setExternalStorageUri(message.getLocalExt().get("l:file_local_uri"));
        }
        return fileContent;
    }

    @Override // X.C577040MdP
    /* renamed from: LJIIL */
    public final BaseContent LIZLLL() {
        FileContent fileContent = (FileContent) super.LIZLLL();
        if (fileContent != null) {
            Message message = this.LIZ;
            Intrinsics.checkNotNullParameter(message, "<this>");
            fileContent.setExternalStorageUri(message.getLocalExt().get("l:file_local_uri"));
        }
        return fileContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C576690Mcq(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 150) {
            C0L1A c0l1a = SettingsFileMessageConfig.LIZ;
            if (SettingsFileMessageConfig.LIZIZ(eachMsg.getConversationType())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
            return new C0MSQ(injectionAware, this);
        }
        return LJFF(injectionAware);
    }
}
