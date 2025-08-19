package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.story.consumers.FamiliarEditBegForStayWorker;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.InfiniExitPageExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.EditPageBackBubbleLogicUnified;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorType;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS525S0200000_53;
import kotlin.jvm.internal.ALambdaS578S0200000_53;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.1In4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2397831In4 implements InterfaceC1385860m3h, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final InterfaceC2397861In7 b;
    public final InterfaceC756950Tfu c;
    public final C0SG4 d;
    public final InterfaceC730710Seg e;
    public final C680150QfK f;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final CreationData LIZIZ() {
        return (CreationData) this.f.getValue(this, g[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C2397831In4.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC1385860m3h
    public final C1385760m3X LIZ(View anchorView) {
        List listListOf;
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        CreationData creationData = (CreationData) this.a.LJII(null, CreationData.class);
        boolean z = false;
        if (!CreationReviewerExtKt.LLLIILIL(creationData)) {
            Intrinsics.checkNotNullParameter(creationData, "<this>");
            if (!CreationReviewerExtKt.LLZLLIL(creationData) || creationData.getShootModel().getShootMode() != 8) {
                return new C1385760m3X(ExitActionDescriptorType.NotMe, null, null, null, 14);
            }
        }
        if (EditPageBackBubbleLogicUnified.LIZ()) {
            if (CreationReviewerExtKt.LLLIIIIL(creationData) && !ExitActionDescriptorExtKt.LJFF()) {
                if (InfiniExitPageExtKt.LIZIZ(LIZIZ()) || CreationReviewerExtKt.LLLZZIL(LIZIZ())) {
                    z = true;
                }
                return ExitActionDescriptorExtKt.LIZIZ("MutilRecordExitActionDescriptorProducer", anchorView, new ALambdaS884S0100000_53(this, 100), new ALambdaS884S0100000_53(this, 101), new ALambdaS884S0100000_53(this, 102), z, CreationReviewerExtKt.Z(LIZIZ()), true);
            }
            if (CreationReviewerExtKt.LLLIIII(creationData)) {
                return ExitActionDescriptorExtKt.LJ("MutilRecordExitActionDescriptorProducer", "FromCrashDirectExit", new ALambdaS884S0100000_53(this, 99));
            }
            if (InfiniExitPageExtKt.LIZ(this.c, this.e, this.d, false, null, 24)) {
                return ExitActionDescriptorExtKt.LIZLLL("MutilRecordExitActionDescriptorProducer", anchorView, new ALambdaS884S0100000_53(this, 103), new ALambdaS884S0100000_53(this, 104));
            }
            return ExitActionDescriptorExtKt.LJ("MutilRecordExitActionDescriptorProducer", "FromShootDirectExit", new ALambdaS884S0100000_53(this, 105));
        }
        if (CreationReviewerExtKt.LLLIIIIL(creationData)) {
            C2268221DjV.LIZ().LJJLL();
            C0TQ4 c0tq4 = C0TQ4.LIZ;
            C2268221DjV.LIZ().LJJLL();
            if (!Intrinsics.areEqual(c0tq4.LIZJ(C19781212Kx.LIZ, null), "album_panel")) {
                C0S0Y c0s0y = new C0S0Y("放弃修改", Integer.valueOf(R.drawable.__res_0x7f082593), true, null, new ALambdaS937S0100000_53(this, 137), 8);
                C0S0Y c0s0y2 = new C0S0Y("保存修改", Integer.valueOf(R.drawable.__res_0x7f08259a), false, null, new ALambdaS937S0100000_53(this, 138), 12);
                C0S0Y c0s0y3 = new C0S0Y("继续拍摄", Integer.valueOf(R.drawable.__res_0x7f082592), false, null, new ALambdaS937S0100000_53(this, 136), 12);
                CreationData creationData2 = (CreationData) this.a.LJII(null, CreationData.class);
                ExitActionDescriptorType exitActionDescriptorType = ExitActionDescriptorType.ShowExitDialog;
                if (CreationReviewerExtKt.Z(creationData2)) {
                    listListOf = CollectionsKt__CollectionsJVMKt.listOf(c0s0y);
                } else {
                    listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C0S0Y[]{c0s0y, c0s0y2, c0s0y3});
                }
                return new C1385760m3X(exitActionDescriptorType, "MutilRecordExitActionDescriptorProducer", null, ExitActionDescriptorExtKt.LIZ(anchorView, listListOf), 4);
            }
        }
        if (CreationReviewerExtKt.LLLIIII(creationData)) {
            return ExitActionDescriptorExtKt.LJ("MutilRecordExitActionDescriptorProducer", "FromCrashDirectExit", new ALambdaS884S0100000_53(this, 98));
        }
        InterfaceC756950Tfu interfaceC756950Tfu = (InterfaceC756950Tfu) this.a.LJII(null, InterfaceC756950Tfu.class);
        C0SG4 c0sg4 = (C0SG4) this.a.LJII(null, C0SG4.class);
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.a.LJIILIIL(null, InterfaceC730710Seg.class);
        this.a.LJII(null, FragmentActivity.class);
        CreationData creationData3 = (CreationData) this.a.LJII(null, CreationData.class);
        if (InfiniExitPageExtKt.LIZ(interfaceC756950Tfu, interfaceC730710Seg, c0sg4, false, null, 24)) {
            String strLIZ = C014P.LIZ();
            Intrinsics.checkNotNullExpressionValue(strLIZ, "text(...)");
            C0S0Y c0s0y4 = new C0S0Y(strLIZ, Integer.valueOf(R.drawable.__res_0x7f082595), true, null, new ALambdaS525S0200000_53(creationData3, this, 16), 8);
            FamiliarEditBegForStayWorker.j.getClass();
            return new C1385760m3X(ExitActionDescriptorType.ShowExitDialog, "MutilRecordExitActionDescriptorProducer", null, ExitActionDescriptorExtKt.LIZ(anchorView, CollectionsKt__CollectionsKt.listOf((Object[]) new C0S0Y[]{c0s0y4, new C0S0Y(FamiliarEditBegForStayWorker.r, Integer.valueOf(R.drawable.__res_0x7f08259a), false, null, new ALambdaS937S0100000_53(this, 139), 12)})), 4);
        }
        return ExitActionDescriptorExtKt.LJ("MutilRecordExitActionDescriptorProducer", "FromShootDirectExit", new ALambdaS578S0200000_53(creationData3, this, 41));
    }

    public C2397831In4(ObjectContainer diContainer, InterfaceC2397861In7 dialogAbility) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(dialogAbility, "dialogAbility");
        this.a = diContainer;
        this.b = dialogAbility;
        this.c = (InterfaceC756950Tfu) diContainer.LJII(null, InterfaceC756950Tfu.class);
        this.d = (C0SG4) diContainer.LJII(null, C0SG4.class);
        this.e = (InterfaceC730710Seg) diContainer.LJIILIIL(null, InterfaceC730710Seg.class);
        this.f = C680170QfM.LIZ(diContainer, CreationData.class);
    }
}
