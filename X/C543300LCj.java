package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.draft.AlbumComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.BizDataComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.CameraComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.DataConfigComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.InfiniEditorComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.PublishComposerDraftModel;
import com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraCreationType;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LCj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C543300LCj implements ISocialCameraCreation {
    public static final C543300LCj LIZ = new C543300LCj();
    public static final ISocialCameraCreation LIZIZ = C543350LCo.LIZ.LIZ(SocialCameraCreationType.DEFAULT, null);
    public static final List<String> LIZJ = CollectionsKt__CollectionsJVMKt.listOf("choose_upload_content");

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final String LIZLLL() {
        return "FOLLOW_SHOOT";
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final String LIZ() {
        return ISocialCameraCreation.DefaultImpls.LJFF(this);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final String LIZIZ() {
        return ISocialCameraCreation.DefaultImpls.LIZLLL(this);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final String LJ() {
        return ISocialCameraCreation.DefaultImpls.LJ(this);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final String LJI() {
        return ISocialCameraCreation.DefaultImpls.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final String LJIIJ() {
        return ISocialCameraCreation.DefaultImpls.LIZJ(this);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final String LJIIJJI() {
        return ISocialCameraCreation.DefaultImpls.LIZIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final Creation LJII(Creation creation) {
        Intrinsics.checkNotNullParameter(creation, "creation");
        Creation creationLJII = LIZIZ.LJII(creation);
        BizData bizData = creationLJII.getBizData();
        if (bizData != null) {
            LIZ.LJIIL(bizData);
        }
        return creationLJII;
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final Creation LJIIIZ(C535300KsH params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Creation creationLJIIIZ = LIZIZ.LJIIIZ(params);
        BizData bizData = creationLJIIIZ.getBizData();
        if (bizData != null) {
            LIZ.LJIIL(bizData);
        }
        return creationLJIIIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIL(BizData bizData) {
        Map linkedHashMap;
        bizData.getCoreTrackParams().put("if_social_diff", ProfileManager.VERSION);
        if (!(bizData instanceof BizDataCompat)) {
            return;
        }
        BizDataSchemaCompat bizDataSchemaCompat = (BizDataSchemaCompat) bizData;
        Map<String, Map<String, String>> composerMob = bizDataSchemaCompat.getComposerMob();
        if (composerMob == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(composerMob)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        Iterator<T> it = LIZJ.iterator();
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("if_social_diff", ProfileManager.VERSION)));
        }
        bizDataSchemaCompat.setComposerMob(linkedHashMap);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final void LIZJ(BizDataComposerDraftModel bizDataComposerDraftModel, BizData bizData) {
        Intrinsics.checkNotNullParameter(bizData, "bizData");
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final void LJIIIIZZ(InfiniEditorComposerDraftModel infiniEditorComposerDraftModel, EditorComposer editorComposer) {
        Intrinsics.checkNotNullParameter(editorComposer, "editorComposer");
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final void LJFF(Function2<? super String, ? super Function1<? super CameraComposerDraftModel, ? extends CameraComposer>, Unit> function2, Function2<? super String, ? super Function1<? super InfiniEditorComposerDraftModel, ? extends EditorComposer>, Unit> function22, Function2<? super String, ? super Function1<? super PublishComposerDraftModel, ? extends PublishComposer>, Unit> function23, Function2<? super String, ? super Function1<? super AlbumComposerDraftModel, ? extends AlbumComposer>, Unit> function24, Function2<? super String, ? super Function1<? super BizDataComposerDraftModel, ? extends BizData>, Unit> function25, Function2<? super String, ? super Function1<? super DataConfigComposerDraftModel, ? extends DataConfig>, Unit> function26) {
        ISocialCameraCreation.DefaultImpls.LJI(this, function2, function22, function23, function24, function25, function26);
    }
}
