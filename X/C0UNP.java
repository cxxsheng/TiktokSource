package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.SectionInteractType;

/* renamed from: X.0UNP, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UNP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SectionInteractType.values().length];
        try {
            iArr[SectionInteractType.PAD_CHANNEL_HEAD_SLIDE_HORIZONTAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.chi.vie.PadChildrenVajraVH$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
