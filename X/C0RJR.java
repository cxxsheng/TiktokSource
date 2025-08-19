package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.photo.jump.PhotoJumper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RJR, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RJR implements C0T73 {
    public final InterfaceC692890Qzs LIZ;

    @Override // X.C0T73
    public void onEvent(AbstractC745520T6d event) {
        C0R9E c0r9e;
        C0R8G c0r8g;
        String str;
        InterfaceC692890Qzs interfaceC692890Qzs;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C0T6V) {
            Object obj = ((C0T6V) event).LIZLLL;
            if ((obj instanceof C0R9E) && (c0r9e = (C0R9E) obj) != null && (c0r8g = c0r9e.LIZ) != null && (str = c0r8g.LIZJ) != null) {
                ToolsLogBusiness.ShareStory shareStory = ToolsLogBusiness.ShareStory.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sourceTag=");
                sb.append(event.LIZ);
                sb.append(", path=");
                sb.append(str);
                C1G59.LJIILJJIL(shareStory, "OnPhotoSaveObserver", StringBuilderCache.release(sb));
                Object obj2 = event.LIZ;
                if (obj2 == PhotoJumper.PhotoJumpNodeTag.SaveEffectFrameBitmapTask) {
                    InterfaceC692890Qzs interfaceC692890Qzs2 = this.LIZ;
                    if (interfaceC692890Qzs2 != null) {
                        interfaceC692890Qzs2.m71(new C0RJX(str) { // from class: X.0RJW
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(str);
                                Intrinsics.checkNotNullParameter(str, "path");
                            }
                        });
                        return;
                    }
                    return;
                }
                if (obj2 != PhotoJumper.PhotoJumpNodeTag.LivePhotoTakeTask || (interfaceC692890Qzs = this.LIZ) == null) {
                    return;
                }
                interfaceC692890Qzs.m71(new C0RJX(str) { // from class: X.0RJV
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(str);
                        Intrinsics.checkNotNullParameter(str, "path");
                    }
                });
            }
        }
    }

    public C0RJR(String netTag, InterfaceC692890Qzs interfaceC692890Qzs) {
        Intrinsics.checkNotNullParameter(netTag, "netTag");
        this.LIZ = interfaceC692890Qzs;
    }
}
