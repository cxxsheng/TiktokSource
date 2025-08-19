package X;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.AtomicTaskPriority;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.AtomicTaskProvider;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.task.ExposeCardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.task.ExposeCardParams;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.GrouponLynxEvent;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.LynxCardInfo;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.LynxEventInfo;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bS3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978120bS3 extends AbstractC978140bS5<C978080bRz> {
    public ExposeCardData LJIIJJI;
    public float LJIIL = AtomicTaskPriority.DiamondExposePriority.getPriority();
    public final C978260bSH LJIILIIL;

    @Override // X.AbstractC978990bTS
    public final float LIZIZ() {
        return this.LJIIL;
    }

    @Override // X.AbstractC978140bS5
    public final C978260bSH LJFF() {
        return this.LJIILIIL;
    }

    @Override // X.AbstractC978990bTS
    public final AbstractC978980bTR LIZ() {
        return new AbstractC977890bRg(this) { // from class: X.0bRz
            public final ExposeCardData LIZLLL;

            @Override // X.InterfaceC979120bTf
            public final String getId() {
                return AtomicTaskProvider.diamondExposeTask.getTaskId();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "builder");
                this.LIZLLL = this.LJIIJJI;
            }

            @Override // X.AbstractC978980bTR, X.InterfaceC979120bTf
            public final void LJIIJ(C979040bTX context) {
                String showName;
                ExposeCardParams exposeData;
                String exposeRawData;
                ExposeCardParams exposeData2;
                Intrinsics.checkNotNullParameter(context, "context");
                Fragment fragment = context.LIZIZ;
                if (fragment != null && fragment.getActivity() != null) {
                    ExposeCardData exposeCardData = this.LIZLLL;
                    JsonObject jsonObject = null;
                    if (exposeCardData != null && (exposeData2 = exposeCardData.getExposeData()) != null) {
                        showName = exposeData2.getShowName();
                    } else {
                        showName = null;
                    }
                    String str = "";
                    if (showName == null) {
                        showName = "";
                    }
                    ExposeCardData exposeCardData2 = this.LIZLLL;
                    if (exposeCardData2 != null && (exposeData = exposeCardData2.getExposeData()) != null && (exposeRawData = exposeData.getExposeRawData()) != null) {
                        str = exposeRawData;
                    }
                    if (this.LIZLLL != null && !TextUtils.isEmpty(showName) && !TextUtils.isEmpty(str)) {
                        JsonElement jsonTree = GsonProtectorUtils.toJsonTree(C021T.LIZIZ(), this.LIZLLL);
                        if (jsonTree instanceof JsonObject) {
                            jsonObject = (JsonObject) jsonTree;
                        }
                        C978100bS1 c978100bS1 = new C978100bS1();
                        c978100bS1.LJIIJJI = new GrouponLynxEvent(CollectionsKt__CollectionsJVMKt.listOf(new LynxCardInfo("diamond", CollectionsKt__CollectionsJVMKt.listOf("nearby_diamond#pages/top_life_service_entrance/template.js"))), "send_event", new LynxEventInfo("sendGrouponLynxEvent", jsonObject));
                        new C978070bRy(c978100bS1).LJIIJ(context);
                    }
                }
            }
        };
    }

    public C978120bS3() {
        C978260bSH c978260bSH = new C978260bSH();
        c978260bSH.LJFF("dialog");
        c978260bSH.LJ("diamond_expose_dialog");
        c978260bSH.LJI(2);
        this.LJIILIIL = c978260bSH;
    }

    @Override // X.AbstractC978990bTS
    public final void LJ(float f) {
        this.LJIIL = f;
    }

    @Override // X.AbstractC978990bTS
    public final AbstractC978990bTS<?> LIZLLL(AtomicTaskStruct struct) {
        Unit unit;
        Intrinsics.checkNotNullParameter(struct, "struct");
        String data = struct.getData();
        if (data == null) {
            unit = null;
        } else {
            try {
                this.LJIIJJI = (ExposeCardData) C021T.LIZ(data, ExposeCardData.class);
                unit = Unit.INSTANCE;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.dia.ta.dia39", "ind", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return this;
            }
        }
        Result.m1866constructorimpl(unit);
        return this;
    }
}
