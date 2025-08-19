package X;

import Y.ACListenerS538S0100000_9;
import android.content.DialogInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.api.DefaultAlbumFlavorService;
import com.ss.android.ugc.aweme.album.model.AlbumComposerFlow;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.ChooseMediaState;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.FlowAlbum;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowControl;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.utils.PermissionUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.0QM5, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QM5 {
    public static final C526060KdN LIZ = new C526060KdN(null, false, null, null, 15);

    /* JADX WARN: Removed duplicated region for block: B:17:0x0023 A[PHI: r2
      0x0023: PHI (r2v3 boolean) = (r2v1 boolean), (r2v0 boolean), (r2v0 boolean), (r2v0 boolean) binds: [B:35:0x005a, B:12:0x0019, B:14:0x001d, B:16:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<java.lang.String> LIZ(android.content.Context r6, com.ss.android.ugc.aweme.album.model.AvAlbumModel r7) {
        /*
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            boolean r0 = com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt.needAdaptToTarget33()
            r5 = 2
            if (r0 == 0) goto L5f
            r4 = 1
            if (r7 == 0) goto L5d
            boolean r0 = r7.r
            if (r0 != 0) goto L5d
            r3 = 0
        L14:
            r2 = r3
            if (r7 == 0) goto L59
            boolean r0 = r7.s
            if (r0 == r4) goto L23
            boolean r0 = r7.x
            if (r0 == r4) goto L23
            boolean r0 = r7.v
            if (r0 != r4) goto L59
        L23:
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager.LJIIJ(r5, r6)
            if (r0 != 0) goto L2e
            java.lang.String r0 = "android.permission.READ_MEDIA_IMAGES"
            r1.add(r0)
        L2e:
            if (r2 == 0) goto L3b
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager.LJIIL(r5, r6)
            if (r0 != 0) goto L3b
            java.lang.String r0 = "android.permission.READ_MEDIA_VIDEO"
            r1.add(r0)
        L3b:
            boolean r0 = com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt.needAdaptToTarget34()
            if (r0 == 0) goto L4a
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager.LJIILL(r5, r6)
            if (r0 == 0) goto L4b
            r1.clear()
        L4a:
            return r1
        L4b:
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L4a
            java.lang.String r0 = "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"
            r1.add(r0)
            return r1
        L59:
            r2 = 1
            if (r3 == 0) goto L2e
            goto L23
        L5d:
            r3 = 1
            goto L14
        L5f:
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager.LJIIIZ(r5, r6)
            if (r0 != 0) goto L4a
            java.lang.String r0 = "android.permission.READ_EXTERNAL_STORAGE"
            r1.add(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0QM5.LIZ(android.content.Context, com.ss.android.ugc.aweme.album.model.AvAlbumModel):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002d A[PHI: r2
      0x002d: PHI (r2v4 boolean) = (r2v3 boolean), (r2v5 boolean) binds: [B:19:0x002a, B:13:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZIZ(androidx.fragment.app.FragmentActivity r5, com.ss.android.ugc.aweme.album.model.AvAlbumModel r6) {
        /*
            boolean r0 = com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt.needAdaptToTarget33()
            r4 = 0
            r3 = 1
            if (r0 == 0) goto L2f
            if (r6 == 0) goto L29
            boolean r0 = r6.r
            if (r0 != 0) goto L29
            r2 = 0
        Lf:
            boolean r0 = r6.s
            if (r0 == r3) goto L1b
            boolean r0 = r6.x
            if (r0 == r3) goto L1b
            boolean r0 = r6.v
            if (r0 != r3) goto L2d
        L1b:
            r1 = r2
            r2 = 1
        L1d:
            r0 = 2
            java.util.List r2 = com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager.LJIJJLI(r5, r0, r2, r1)
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L32
            return r4
        L29:
            r2 = 1
            if (r6 == 0) goto L2d
            goto Lf
        L2d:
            r1 = 1
            goto L1d
        L2f:
            r1 = 1
            r2 = 1
            goto L1d
        L32:
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 34
            if (r1 < r0) goto L41
            java.lang.String r0 = "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"
            boolean r0 = r2.contains(r0)
            if (r0 != 0) goto L41
            return r4
        L41:
            com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager.LJJIIJ()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0QM5.LIZIZ(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.album.model.AvAlbumModel):boolean");
    }

    public static final void LIZJ(AVMediaChooseBaseFragment aVMediaChooseBaseFragment, AvAlbumModel avAlbumModel) {
        ShortVideoContext shortVideoContext;
        Creation creation;
        FlowConfig flowConfig;
        FlowAlbum flowAlbum;
        FlowControl nextFlowControl;
        AlbumComposerFlow albumComposerFlow;
        IFlowControlUIAlbum flowControlUIAlbum;
        Intrinsics.checkNotNullParameter(aVMediaChooseBaseFragment, "<this>");
        if (aVMediaChooseBaseFragment.getActivity() == null) {
            return;
        }
        FragmentActivity activity = aVMediaChooseBaseFragment.getActivity();
        if (activity != null && avAlbumModel != null && avAlbumModel.b != null && avAlbumModel != null && (shortVideoContext = avAlbumModel.b) != null && (creation = shortVideoContext.U6) != null && (flowConfig = creation.getFlowConfig()) != null && (flowAlbum = flowConfig.getFlowAlbum()) != null && (nextFlowControl = flowAlbum.getNextFlowControl()) != null && (albumComposerFlow = avAlbumModel.d5) != null && (flowControlUIAlbum = albumComposerFlow.getFlowControlUIAlbum(nextFlowControl.getUiTag())) != null && flowControlUIAlbum.showStoragePermissionGuideDialog(activity, new ALambdaS847S0100000_16(activity, 239))) {
            return;
        }
        FragmentActivity activity2 = aVMediaChooseBaseFragment.getActivity();
        Intrinsics.checkNotNull(activity2);
        DefaultAlbumFlavorService.LJ().LIZ();
        String string = activity2.getString(R.string.__res_0x7f11050d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        FragmentActivity activity3 = aVMediaChooseBaseFragment.getActivity();
        Intrinsics.checkNotNull(activity3);
        PermissionUtils.LJ(activity3, string, new DialogInterface.OnCancelListener() { // from class: X.0QM6
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
            }
        }, new DialogInterface.OnClickListener() { // from class: X.0QM7
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
            }
        }, new ACListenerS538S0100000_9(aVMediaChooseBaseFragment, 1));
    }

    public static final void LIZLLL(ChooseMediaViewModel model, Fragment fragment, Function0 callback) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(callback, "callback");
        model.Zk1(fragment, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.utils.ChooseMediaExtensionKt$subscribePermissionState$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ChooseMediaState) obj).getPermissionState();
            }
        }, new SubscriptionConfig(), new ALambdaS900S0100000_16(callback, (Function0<Unit>) 216));
    }
}
