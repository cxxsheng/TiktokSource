package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishGeneralAnchorSettingItem;
import defpackage.v2;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Yq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20836116Yq extends PublishGeneralAnchorSettingItem {
    public boolean r;
    public InterfaceC20836216Yr s;

    public final void setStateChangeCB(InterfaceC20836216Yr interfaceC20836216Yr) {
        this.s = interfaceC20836216Yr;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.PublishGeneralAnchorSettingItem, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.pu.ui.BusinessGoodsPublishSettingItem", "com_ss_android_ugc_aweme_commerce_sdk_anchor_publish_ui_BusinessGoodsPublishSettingItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20836116Yq(Context context) {
        String strLIZ;
        boolean z;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setTitle(R.string.__res_0x7f11379e);
        if (TiktokSkinHelper.isNightMode()) {
            strLIZ = C618770O8q.LIZIZ();
        } else {
            strLIZ = C618770O8q.LIZ();
        }
        if (strLIZ.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            getLeftDrawableView().getHierarchy().setPlaceholderImage(R.drawable.__res_0x7f0825a7);
            RemoteImageView leftDrawableView = getLeftDrawableView();
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(strLIZ));
            FrescoHelper.LJIIJJI(urlModel, leftDrawableView);
        } else {
            setDrawableLeft(R.drawable.__res_0x7f0825a7);
        }
        setSubtitle((String) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setBusinessGoodsInfo(com.ss.android.ugc.aweme.shortvideo.model.BusinessGoodsPublishModel r8) {
        /*
            r7 = this;
            if (r8 != 0) goto L3
            return
        L3:
            java.lang.String r0 = r8.LIZIZ()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r4 = 0
            r6 = 1
            r5 = 0
            if (r0 != 0) goto L6f
            java.lang.String r0 = r8.LIZIZ()
            r7.setTitle(r0)
            r7.r = r6
            com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager r0 = com.ss.android.ugc.aweme.commercialize.anchor.AnchorListService.LJIIIIZZ()
            if (r0 == 0) goto L68
            java.util.List r0 = r0.getAnchorList()
            if (r0 == 0) goto L68
            java.util.Iterator r3 = r0.iterator()
        L29:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L66
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct r0 = (com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct) r0
            int r1 = r0.getType()
            r0 = 3
            if (r1 != r0) goto L29
        L3d:
            com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct r2 = (com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct) r2
            if (r2 == 0) goto L68
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r2.LIZ()
            if (r1 == 0) goto L68
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r7.getLeftDrawableView()
            com.ss.android.ugc.aweme.base.FrescoHelper.LJIIJJI(r1, r0)
        L4e:
            X.16Yr r1 = r7.s
            if (r1 == 0) goto L62
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r0 = r8.LIZIZ()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r0 = r0 ^ 1
            r1.LIZ(r0)
        L62:
            r7.setSubtitle(r4)
            return
        L66:
            r2 = r4
            goto L3d
        L68:
            r0 = 2131243600(0x7f083250, float:1.8103624E38)
            r7.setDrawableLeft(r0)
            goto L4e
        L6f:
            r0 = 2131834782(0x7f11379e, float:1.9302684E38)
            r7.setTitle(r0)
            r7.r = r5
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            if (r0 == 0) goto Lb4
            java.lang.String r3 = X.C618770O8q.LIZIZ()
        L81:
            int r0 = r3.length()
            if (r0 <= 0) goto Lb2
            r0 = 1
        L88:
            r1 = 2131240359(0x7f0825a7, float:1.809705E38)
            if (r0 == 0) goto Lb9
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r7.getLeftDrawableView()
            com.facebook.drawee.interfaces.DraweeHierarchy r0 = r0.getHierarchy()
            com.facebook.drawee.generic.GenericDraweeHierarchy r0 = (com.facebook.drawee.generic.GenericDraweeHierarchy) r0
            r0.setPlaceholderImage(r1)
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r2 = r7.getLeftDrawableView()
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = new com.ss.android.ugc.aweme.base.model.UrlModel
            r1.<init>()
            java.lang.String[] r0 = new java.lang.String[r6]
            r0[r5] = r3
            java.util.List r0 = kotlin.collections.CollectionsKt.mutableListOf(r0)
            r1.setUrlList(r0)
            com.ss.android.ugc.aweme.base.FrescoHelper.LJIIJJI(r1, r2)
            goto L4e
        Lb2:
            r0 = 0
            goto L88
        Lb4:
            java.lang.String r3 = X.C618770O8q.LIZ()
            goto L81
        Lb9:
            r7.setDrawableLeft(r1)
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20836116Yq.setBusinessGoodsInfo(com.ss.android.ugc.aweme.shortvideo.model.BusinessGoodsPublishModel):void");
    }
}
