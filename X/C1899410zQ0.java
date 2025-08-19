package X;

import com.bytedance.android.blender.base.core.network.prefetch.DslLoadType;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0zQ0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1899410zQ0 extends C029E implements InterfaceC1899400zPz {
    public SlcTemplateInfo LIZIZ;
    public boolean LIZJ;

    @Override // X.InterfaceC1899400zPz
    public final SlcTemplateInfo LJJJJJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1899400zPz
    public final void destroy() {
        destory();
        this.LIZIZ = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1899410zQ0(WeakReference<C1EGP> blenderContext) {
        super(blenderContext);
        Intrinsics.checkNotNullParameter(blenderContext, "blenderContext");
    }

    public final void LJJLIIIJILLIZJL(SlcTemplateInfo slcTemplateInfo) {
        String str;
        SlcTemplateInfo slcTemplateInfo2 = this.LIZIZ;
        String str2 = Logger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(slcTemplateInfo);
        sb.append("____");
        sb.append(slcTemplateInfo2);
        sb.append("___templateInfo_test");
        Logger.LIZ(StringBuilderCache.release(sb));
        String str3 = slcTemplateInfo.LIZ;
        String str4 = null;
        if (slcTemplateInfo2 != null) {
            str = slcTemplateInfo2.LIZ;
        } else {
            str = null;
        }
        if (str3 == str) {
            String str5 = slcTemplateInfo.LIZJ;
            if (slcTemplateInfo2 != null) {
                str4 = slcTemplateInfo2.LIZJ;
            }
            if (str5 == str4) {
                return;
            }
        }
        this.LIZIZ = slcTemplateInfo;
    }

    @Override // X.InterfaceC1899400zPz
    public final void LJJIJIIJIL(String type, JSONObject dsl) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(dsl, "dsl");
        try {
            DslLoadType dslLoadType = DslLoadType.SERVER;
            if (Intrinsics.areEqual(type, dslLoadType.getValue())) {
                this.LIZJ = true;
            }
            if (!Intrinsics.areEqual(type, dslLoadType.getValue()) && this.LIZJ) {
                return;
            }
            String str = Logger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[block][engine]create with dsl, resource_type: ");
            sb.append(type);
            Logger.LJ(StringBuilderCache.release(sb), "CreateDslInfo");
            LJJLIIIJILLIZJL(new SlcTemplateInfo(JSONObjectProtectorUtils.getString(dsl, "name"), JSONObjectProtectorUtils.getString(dsl, "name"), JSONObjectProtectorUtils.getString(dsl, "version"), null, JSONObjectProtectorUtils.getString(dsl, "dsl"), 56));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.ren.ble10", "updateTemplateInfoByDsl", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("[block][engine]create with dsl, error", th);
        }
    }
}
