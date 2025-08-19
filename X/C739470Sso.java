package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.HashTagStickerNewStyle;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.infini.toolbar.guide.HashtagGuideManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.HashTagSticker;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* renamed from: X.0Sso, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739470Sso extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] s;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2249m;
    public final LifecycleOwner n;
    public final C680150QfK o;
    public boolean p;
    public final C680150QfK q;
    public final C680150QfK r;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f1107bb;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f082f31;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f1107bb;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.HASH_TAG;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2249m;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C739470Sso.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C739470Sso.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C739470Sso.class, "openConfigApi", "getOpenConfigApi()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        C680150QfK c680150QfK = this.q;
        KProperty<?>[] kPropertyArr = s;
        CreationData creationData = (CreationData) c680150QfK.getValue(this, kPropertyArr[1]);
        InterfaceC729650Scy interfaceC729650Scy = (InterfaceC729650Scy) this.r.getValue(this, kPropertyArr[2]);
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if ((interfaceC729650Scy != null && !interfaceC729650Scy.dq()) || !HashTagStickerNewStyle.getEnable() || CreationReviewerExtKt.LLLIZZ(creationData) || C2268221DjV.LIZ().getAccountService().isChildrenMode() || ComplianceServiceProvider.teenModeService().isTeenModeON() || Intrinsics.areEqual(creationData.getEditReportModel().getShootWay(), "shopping_comment") || CreationReviewerExtKt.LLLILZLLLI(creationData)) {
            return false;
        }
        String shootWay = creationData.getEditReportModel().getShootWay();
        if (shootWay != null && StringsKt__StringsJVMKt.startsWith$default(shootWay, "diary_lite", false, 2, null)) {
            return false;
        }
        CommentVideoModel commentVideoModel = creationData.getCommentVideoModel();
        if ((commentVideoModel == null || commentVideoModel.getType() != 5) && !Intrinsics.areEqual(creationData.getEditReportModel().getShootWay(), "cmt_upload") && !C2317371Fga.LJIJI.isOverSeaUser()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.o.getValue(this, s[0]);
        HashTagSticker hashTagStickerAT = null;
        if (interfaceC730710Seg != null && (interfaceC737140Sp3Hf0 = interfaceC730710Seg.hf0()) != null) {
            InterfaceC737840SqB interfaceC737840SqB = (InterfaceC737840SqB) interfaceC737140Sp3Hf0.getApiInstance(InterfaceC737840SqB.class);
            if (interfaceC737840SqB != null) {
                hashTagStickerAT = interfaceC737840SqB.aT();
            }
            InterfaceC739120SsF interfaceC739120SsF = (InterfaceC739120SsF) interfaceC737140Sp3Hf0.getApiInstance(InterfaceC739120SsF.class);
            if (interfaceC739120SsF != null) {
                interfaceC739120SsF.CL0(hashTagStickerAT, "toolbar_entrance");
            }
        }
    }

    public C739470Sso(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2249m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.q = C680170QfM.LIZ(diContainer, CreationData.class);
        this.r = C680170QfM.LIZ(diContainer, InterfaceC729650Scy.class);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJ(SmartImageView smartImageView, View view) {
        Lazy lazy = HashtagGuideManager.LIZ;
        if (!((Keva) lazy.getValue()).getBoolean("key_show", false) && smartImageView != null) {
            FragmentActivity activity = LJI();
            Intrinsics.checkNotNullParameter(activity, "activity");
            C425560Gff c425560Gff = HashtagGuideManager.LIZIZ;
            if (c425560Gff != null) {
                c425560Gff.LIZ();
            }
            C425560Gff c425560Gff2 = new C425560Gff(1679);
            HashtagGuideManager.LIZIZ = c425560Gff2;
            c425560Gff2.LIZJ(activity, smartImageView, null, "");
            ((Keva) lazy.getValue()).storeBoolean("key_show", true);
            this.p = true;
            TimonTransmit.android_view_View_postDelayed(smartImageView, new Runnable() { // from class: X.0Ssp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C739470Sso c739470Sso = this.a;
                    if (c739470Sso.p) {
                        C425560Gff c425560Gff3 = HashtagGuideManager.LIZIZ;
                        if (c425560Gff3 != null) {
                            c425560Gff3.LIZIZ();
                        }
                        c739470Sso.p = false;
                    }
                }
            }, PageSessionHandleDelay.DEFAULT);
        }
        return this.p;
    }
}
