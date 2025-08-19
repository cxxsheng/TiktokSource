package X;

import android.text.Editable;
import android.text.NoCopySpan;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vNE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743930vNE extends Editable.Factory {
    public static final /* synthetic */ int LIZJ = 0;
    public final List<NoCopySpan> LIZ;
    public final Class<?> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1743930vNE(List<? extends NoCopySpan> watchers) {
        Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass;
        Intrinsics.checkNotNullParameter(watchers, "watchers");
        this.LIZ = watchers;
        try {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(C1743930vNE.class.getClassLoader(), "android.text.DynamicLayout$ChangeWatcher");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.ut.emo15", "<i", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e(e);
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = null;
        }
        this.LIZIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass;
    }

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Editable editableNewEditable;
        if (charSequence == null) {
            Editable editableNewEditable2 = super.newEditable(charSequence);
            Intrinsics.checkNotNullExpressionValue(editableNewEditable2, "newEditable(...)");
            return editableNewEditable2;
        }
        Class<?> cls = this.LIZIZ;
        if (cls != null) {
            editableNewEditable = new C2285811ESi(cls, charSequence);
        } else {
            editableNewEditable = super.newEditable(charSequence);
        }
        Iterator<NoCopySpan> it = this.LIZ.iterator();
        while (it.hasNext()) {
            editableNewEditable.setSpan(it.next(), 0, charSequence.length(), 16711698);
        }
        Intrinsics.checkNotNull(editableNewEditable);
        return editableNewEditable;
    }
}
