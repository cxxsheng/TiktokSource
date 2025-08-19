package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.draft.AlbumComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.BizDataComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.CameraComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.DataConfigComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FeatureConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FlowConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.InfiniEditorComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.PublishComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraConfig;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0LCn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC543340LCn {
    void LIZ();

    void LIZIZ();

    void LIZJ(Activity activity, String str);

    String LIZLLL(String str, String str2);

    void LJ(Function2<? super String, ? super Function1<? super CameraComposerDraftModel, ? extends CameraComposer>, Unit> function2, Function2<? super String, ? super Function1<? super InfiniEditorComposerDraftModel, ? extends EditorComposer>, Unit> function22, Function2<? super String, ? super Function1<? super PublishComposerDraftModel, ? extends PublishComposer>, Unit> function23, Function2<? super String, ? super Function1<? super AlbumComposerDraftModel, ? extends AlbumComposer>, Unit> function24, Function2<? super String, ? super Function1<? super BizDataComposerDraftModel, ? extends BizData>, Unit> function25, Function2<? super String, ? super Function1<? super DataConfigComposerDraftModel, ? extends DataConfig>, Unit> function26, Function2<? super String, ? super Function1<? super FeatureConfigDraftModel, ? extends FeatureConfig>, Unit> function27, Function2<? super String, ? super Function1<? super FlowConfigDraftModel, ? extends FlowConfig>, Unit> function28);

    void LJFF(Activity activity, String str, String str2, SocialCameraConfig socialCameraConfig);

    void LJI(Activity activity, String str, SocialCameraConfig socialCameraConfig);

    Creation LJII(Creation creation, SocialCameraConfig socialCameraConfig, Map<String, ? extends Object> map);

    void LJIIIIZZ();

    void LJIIIZ();

    void LJIIJ();

    void LJIIJJI(Creation creation);

    void LJIIL();

    void LJIILIIL(Activity activity, Creation creation);

    void LJIILJJIL();

    void LJIILL();

    Creation LJIILLIIL(String str, String str2, SocialCameraConfig socialCameraConfig, Map<String, ? extends Object> map);

    boolean LJIIZILJ(Creation creation);

    void LJIJ();
}
