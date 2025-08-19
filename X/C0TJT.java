package X;

import com.ss.android.ugc.aweme.draft.model.DefaultSelectStickerPoi;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AppletXiguaPublishSaveInfo;
import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult;
import com.ss.android.ugc.aweme.shortvideo.edit.OpenPlatformMicroAppExtraInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.event.CoverInfo;
import com.ss.android.ugc.aweme.shortvideo.model.AnchorNoteModel;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.poi.POIModel;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0TJT, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TJT {
    public final PublishModel LIZ;
    public final int LIZIZ;
    public final POIModel LIZJ;
    public final DefaultSelectStickerPoi LIZLLL;
    public final List<AVChallenge> LJ;
    public int LJFF;
    public final CoverInfo LJI;
    public final CompileProbeResult LJII;
    public CommerceModel LJIIIIZZ;
    public int LJIIIZ;
    public String LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public String LJIILIIL;
    public List<User> LJIILJJIL;
    public List<User> LJIILL;
    public int LJIILLIIL;
    public PublishExternalModel LJIIZILJ;
    public NearbyModel LJIJ;
    public ImageAlbumData LJIJI;
    public MainBusinessContext LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public AppletXiguaPublishSaveInfo LJJI;
    public AnchorNoteModel LJJIFFI;
    public ArrayList<ImportVideoInfo> LJJII;
    public EditShareModel LJJIII;
    public OpenPlatformMicroAppExtraInfo LJJIIJ;
    public SlideImageTemplateModel LJJIIJZLJL;
    public SlideGenericTemplateModel LJJIIZ;

    public C0TJT(PublishModel publishModel, int i, POIModel pOIModel, List list, DefaultSelectStickerPoi defaultSelectStickerPoi, CoverInfo coverInfo, CompileProbeResult compileProbeResult, PublishExternalModel publishExternalModel, NearbyModel nearbyModel, ArrayList arrayList, EditShareModel editShareModel, OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfo) {
        new ArrayList();
        this.LIZ = publishModel;
        this.LIZIZ = i;
        this.LIZJ = pOIModel;
        this.LJ = list;
        this.LIZLLL = defaultSelectStickerPoi;
        this.LJI = coverInfo;
        this.LJII = compileProbeResult;
        this.LJIIZILJ = publishExternalModel;
        this.LJIJ = nearbyModel;
        this.LJJII = arrayList;
        this.LJJIII = editShareModel;
        this.LJJIIJ = openPlatformMicroAppExtraInfo;
    }
}
