package X;

import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GuX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2351501GuX implements C0L02, WeakHandler.IHandler {
    public int a;
    public int b;
    public boolean c;
    public List<AvatarUri> d = new ArrayList();
    public C540020Kzt e;
    public InterfaceC2351531Gua f;

    @Override // X.C0L02
    public final void onUploadAvatar() {
    }

    @Override // X.C0L02
    public final void onChooseAvatar(String str) {
        InterfaceC2351531Gua interfaceC2351531Gua = this.f;
        if (interfaceC2351531Gua != null) {
            interfaceC2351531Gua.onChooseAvatarSuccess(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC2351531Gua interfaceC2351531Gua = this.f;
        if (interfaceC2351531Gua == null || this.c) {
            return;
        }
        this.a++;
        Object obj = msg.obj;
        if (obj instanceof Exception) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Exception");
            interfaceC2351531Gua.onAvatarUploadFailed((Exception) obj);
            this.c = true;
            return;
        }
        if (obj instanceof AvatarUri) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.AvatarUri");
            interfaceC2351531Gua.onAvatarUploadSuccess((AvatarUri) obj);
            List<AvatarUri> list = this.d;
            Object obj2 = msg.obj;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.AvatarUri");
            list.add(obj2);
        }
        if (this.a == this.b) {
            InterfaceC2351531Gua interfaceC2351531Gua2 = this.f;
            if (interfaceC2351531Gua2 != null) {
                interfaceC2351531Gua2.nf1(this.d);
            }
            this.d = new ArrayList();
        }
    }
}
