package X;

import Y.ACListenerS32S0300000_33;
import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.media.BdpMediaEntity;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import java.io.File;

/* renamed from: X.0wMv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1782180wMv extends Fragment implements SceneInterface {
    public ImageView c;
    public ImageView d;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/bdp/appbase/media/chooser/view/BdpMediaPreviewItemFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "BdpMediaPreviewItemFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        setRetainInstance(true);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws IllegalArgumentException {
        super.onViewCreated(view, bundle);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.axx);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.axy);
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        BdpMediaEntity bdpMediaEntity = (BdpMediaEntity) arguments.getParcelable("media");
        Context applicationContext = getContext().getApplicationContext();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (bdpMediaEntity.mediaType == 3) {
                try {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    mediaMetadataRetriever.setDataSource(bdpMediaEntity.path);
                    this.c.setImageBitmap(mediaMetadataRetriever.getFrameAtTime());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.med.cho3.v.bdp92", "inplav", "java/lang/Exception", ProfileManager.VERSION);
                    String strLIZ = C1781670wM6.LIZ(applicationContext, bdpMediaEntity.id);
                    if (strLIZ != null && new File(strLIZ).exists()) {
                        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(new File(strLIZ));
                        bdpLoadImageOptions.centerCrop();
                        bdpLoadImageOptions.resize(WindowAdapterUtil.getScreenAvailableWidth(activity), UIUtils.getScreenHeight(applicationContext));
                        bdpLoadImageOptions.into(this.c);
                        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(applicationContext, bdpLoadImageOptions);
                    } else {
                        new C1782210wMy();
                        C1782210wMy.LIZ(bdpMediaEntity.path, this.c);
                    }
                }
                this.d.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new ACListenerS32S0300000_33(bdpMediaEntity, this, applicationContext, 9));
                return;
            }
            BdpLoadImageOptions bdpLoadImageOptions2 = new BdpLoadImageOptions(new File(bdpMediaEntity.path));
            bdpLoadImageOptions2.centerCrop();
            bdpLoadImageOptions2.resize(WindowAdapterUtil.getScreenAvailableWidth(activity), UIUtils.getScreenHeight(applicationContext));
            bdpLoadImageOptions2.into(this.c);
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(applicationContext, bdpLoadImageOptions2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d059c, viewGroup, false);
    }
}
