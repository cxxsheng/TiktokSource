package X;

import Y.AObjectS112S0000000_18;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.draft.model.CutSameEditData;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.effect.AIEffectCaptionModel;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.effect.MultiSegmentPropExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.groot.GrootStickerModel;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.ktv.KtvRecordParam;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.pitaya.PublishPitayaResult;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.AppletXiguaPublishSaveInfo;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ClientCherEffectParam;
import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.VideoSyncStruct;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.beauty.EditBeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LowQualityModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.PoiIndirect;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditDuetModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GeneralPostMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideEffectMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.DynamicTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdvanceEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniNativeTextData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniShootModel;
import com.ss.android.ugc.aweme.shortvideo.model.AnchorNoteModel;
import com.ss.android.ugc.aweme.shortvideo.model.EditScanModel;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.ImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.model.UploadNewMomentInfo;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishConfigModel;
import com.ss.android.ugc.aweme.shortvideo.reaction.ReactionParams;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadSpeedInfo;
import com.ss.android.ugc.aweme.shortvideo.util.AnchorStage;
import com.ss.android.ugc.aweme.smartvideo.MvMobData;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.sticker.data.CreateAnchorInfo;
import com.ss.android.ugc.aweme.sticker.data.GrootDetailInfoStruct;
import com.ss.android.ugc.aweme.sticker.data.GrootModelResultStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.ScanInteractionStruct;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import com.ss.ugc.aweme.creative.AspectRatioData;
import com.ss.ugc.aweme.creative.BeautyModel;
import com.ss.ugc.aweme.creative.CaptionModel;
import com.ss.ugc.aweme.creative.Chapter;
import com.ss.ugc.aweme.creative.FilterModel;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import com.ss.ugc.aweme.creative.RecordModel;
import com.ss.ugc.aweme.creative.RecordSegmentStickerModel;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import com.ss.ugc.aweme.creative.TranscodingModel;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import com.ss.ugc.aweme.live.LiveModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import com.ss.ugc.aweme.poi.POIModel;
import com.ss.ugc.aweme.social.SocialData;
import com.ss.ugc.aweme.social.UnModifyPublishParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Triple;
import org.json.JSONArray;

/* renamed from: X.0T3x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public interface InterfaceC744940T3x {
    boolean Ai();

    HashMap<String, String> Aj();

    int Ak();

    String Al();

    void Am(EventMapBuilder eventMapBuilder);

    ShareToStoryModel An();

    LiveModel Ao();

    int Ap();

    AIGCStickerModel Aq();

    UnModifyPublishParams Ar();

    int Bi();

    ArrayList<String> Bj();

    void Bk(EventMapBuilder eventMapBuilder);

    boolean Bl();

    boolean Bm();

    RedPacketInfo Bn();

    String Bo();

    String Bp();

    String Bq();

    void Br();

    boolean Ci();

    String Cj(boolean z);

    void Ck(EventMapBuilder eventMapBuilder);

    String Cl();

    boolean Cm();

    String Cn();

    boolean Co();

    String Cp();

    boolean Cq();

    String Cr();

    boolean Di();

    int Dj();

    boolean Dk();

    int Dl();

    boolean Dm();

    String Dn();

    String Do();

    boolean Dp();

    String Dq();

    BeautifySegmentInfo Dr();

    List<String> Ei();

    int Ej();

    boolean Ek();

    boolean El();

    boolean Em();

    ArrayList<String> En();

    Integer Eo();

    boolean Ep();

    int Eq();

    boolean Er();

    boolean Fi();

    boolean Fj();

    EnableMode Fk();

    boolean Fl();

    boolean Fm();

    boolean Fn();

    String Fo();

    boolean Fp();

    String Fq();

    String Fr();

    boolean Gi();

    String Gj();

    Pair<String, List<TextExtraStruct>> Gk(InterfaceC744940T3x interfaceC744940T3x);

    String Gl();

    boolean Gm();

    Map<String, String> Gn();

    int Go();

    String Gp();

    String Gq();

    String Gr();

    String Hi();

    String Hj();

    boolean Hk();

    ArrayList<Integer> Hl();

    void Hm(AVMusic aVMusic);

    String Hn(AObjectS112S0000000_18 aObjectS112S0000000_18);

    int Ho();

    String Hp();

    RecordModel Hq();

    boolean Hr();

    String Ii();

    EffectPointModel Ij();

    String Ik();

    PixelPlasticModel Il();

    boolean Im();

    boolean In();

    boolean Io();

    int Ip();

    String Iq();

    boolean Ir();

    boolean Ji();

    String Jj();

    boolean Jk();

    int Jl();

    boolean Jm();

    MultiEditVideoStatusRecordData Jn();

    PublishExternalModel Jo();

    int Jp();

    boolean Jq();

    boolean Jr();

    boolean Ke();

    boolean Ki();

    boolean Kj();

    boolean Kk();

    String Kl();

    boolean Km();

    void Kn();

    C0TLA Ko();

    void Kp(String str, List list);

    boolean Kq();

    boolean Kr();

    int LIZ();

    void LIZIZ(float f);

    void LIZJ(float f);

    boolean LIZLLL();

    InteractStickerStruct LJ();

    boolean LJFF();

    KtvRecordParam LJI();

    String LJII();

    boolean LJIIIIZZ();

    Integer LJIIIZ();

    boolean LJIIJ();

    String LJIIJJI();

    int LJIIL();

    CanvasVideoData LJIILIIL();

    MvCreateVideoData LJIILJJIL();

    String LJIILL();

    boolean LJIILLIIL();

    int LJIIZILJ();

    boolean LJIJ();

    AspectRatioData LJIJI();

    boolean LJIJJ();

    boolean LJIJJLI();

    boolean LJIL();

    InteractStickerStruct LJJ();

    boolean LJJI();

    EditMusicModel LJJIFFI();

    CompileProbeResult LJJII();

    String LJJIII();

    boolean LJJIIJ();

    Triple<Integer, Integer, Integer> LJJIIJZLJL();

    ChallengeCenter LJJIIZ();

    InfoStickerModel LJJIIZI();

    boolean LJJIJ();

    boolean LJJIJIIJI();

    boolean LLIIIL();

    String Le();

    InterfaceC744920T3v Li();

    List<AIEffectCaptionModel> Lj();

    Collection<InteractStickerStruct> Lk(InteractTrackPage interactTrackPage);

    String Ll();

    String Lm();

    boolean Ln();

    String Lo();

    void Lp(LinkedHashMap<String, String> linkedHashMap);

    int Lq();

    String Lr();

    boolean Mi();

    String Mj();

    String Mk();

    void Ml(LinkedHashMap<String, String> linkedHashMap);

    boolean Mm();

    String Mn();

    boolean Mo();

    String Mp();

    String Mq();

    int Mr();

    void Ni(Map<String, Object> map);

    List<SlideGenericTemplateModel> Nj();

    boolean Nk();

    GeneralPostMobData Nl();

    String Nm();

    String Nn();

    int No();

    String Np();

    String Nq();

    RecordSegmentStickerModel Nr();

    boolean Oi();

    ExtractFramesModel Oj();

    boolean Ok();

    String Ol();

    EditImportModel Om();

    String On();

    int Oo();

    String Op();

    String Oq();

    String Or();

    boolean Pb();

    boolean Pi(String str);

    String Pj();

    void Pk(PublishPitayaResult publishPitayaResult);

    String Pl();

    int Pm();

    EditOriginTextModel Pn();

    LivePhotoDraftModel Po();

    void Pp(LinkedHashMap<String, String> linkedHashMap);

    EditDuetModel Pq();

    float Pr();

    boolean Qi();

    String Qj();

    boolean Qk();

    void Ql(LinkedHashMap<String, String> linkedHashMap);

    boolean Qm();

    boolean Qn();

    String Qo();

    boolean Qp();

    List<TextExtraStruct> Qq();

    boolean Qr();

    BaseShortVideoContext Ri();

    boolean Rj();

    boolean Rk();

    String Rl();

    Map<String, String> Rm();

    String Rn();

    String Ro();

    Integer Rp();

    boolean Rq();

    String Rr();

    List<ScanInteractionStruct> Si();

    LowQualityModel Sj();

    String Sk();

    boolean Sl();

    boolean Sm();

    String Sn();

    void So(LinkedHashMap<String, String> linkedHashMap);

    boolean Sp();

    boolean Sq();

    boolean Sr();

    boolean Ti();

    String Tj();

    String Tk();

    InfiniShootModel Tl();

    boolean Tm();

    boolean Tn();

    void To(EventMapBuilder eventMapBuilder);

    String Tp();

    float Tq();

    Boolean Tr();

    String Ui();

    int Uj();

    String Uk();

    String Ul();

    boolean Um();

    boolean Un();

    String Uo();

    boolean Up();

    int Uq();

    void Ur(JSONArray jSONArray);

    String Vi();

    CutSameEditData Vj();

    ArrayList<ImportVideoInfo> Vk();

    Integer Vl();

    FilterModel Vm();

    int Vn();

    String Vo();

    Map<String, Object> Vp();

    AdvanceEditorModel Vq();

    boolean Vr();

    void Wi(EventMapBuilder eventMapBuilder);

    Boolean Wj();

    void Wk(EventMapBuilder eventMapBuilder);

    boolean Wl();

    boolean Wm();

    String Wn();

    Integer Wo();

    int Wp();

    SlideGenericTemplateModel Wq();

    int Wr();

    List Xi(InteractTrackPage interactTrackPage);

    boolean Xj();

    String Xk();

    String Xl();

    int Xm();

    String Xn();

    String Xo();

    void Xp(LinkedHashMap<String, String> linkedHashMap, List<CreateAnchorInfo> list);

    ArrayList<String> Xq();

    EditBeautifySegmentInfo Xr();

    boolean Yi();

    ArrayList<MediaModel> Yj();

    boolean Yk();

    String Yl();

    boolean Ym();

    String Yn();

    String Yo();

    String Yp();

    String Yq();

    String Yr();

    boolean Zi();

    List<TextStickerTextWrap> Zj();

    boolean Zk();

    Pair<String, Integer> Zl();

    boolean Zm();

    boolean Zn();

    String Zo();

    boolean Zp();

    void Zq(LinkedHashMap<String, String> linkedHashMap);

    String Zr();

    String aj();

    String ak();

    String al();

    void am(EventMapBuilder eventMapBuilder);

    boolean an();

    int ao();

    boolean ap();

    String aq();

    String ar();

    void as(LinkedHashMap<String, String> linkedHashMap);

    void bj(EventMapBuilder eventMapBuilder);

    C0SFV bk();

    ClientCherEffectParam bl();

    boolean bm();

    String bn();

    String bo();

    void bp(EventMapBuilder eventMapBuilder);

    boolean bq();

    String br();

    PublishPitayaResult bs();

    SlideGenericTemplateModel cj();

    CaptionModel ck();

    String cl();

    List<VideoCutInfo> cm();

    String cn();

    Integer co();

    boolean cp();

    boolean cq();

    SlideImageTemplateModel cr();

    String cs();

    boolean dj();

    void dk(EventMapBuilder eventMapBuilder);

    String dl();

    MvMobData dm();

    String dn();

    /* renamed from: do, reason: not valid java name */
    Integer mo14do();

    void dp(LinkedHashMap<String, String> linkedHashMap);

    boolean dq();

    String dr();

    String ds();

    void ej();

    String ek();

    String el();

    boolean em();

    int en();

    void eo(int i);

    void ep(EventMapBuilder eventMapBuilder);

    boolean eq();

    boolean er();

    SlideEffectMusicModel es();

    String fj();

    ArrayList<EffectPointModel> fk();

    boolean fl();

    void fm(LinkedHashMap<String, String> linkedHashMap);

    boolean fn();

    MultiEditVideoRecordData fo();

    boolean fp();

    String fq();

    int fr();

    boolean fs();

    AigcInfoModel getAigcInfoModel();

    UrlModel getAudioTrack();

    String getAwemeId();

    int getAwemeType();

    BeautyModel getBeautyModel();

    int getCamera();

    String getCameraType();

    String getCity();

    CommentVideoModel getCommentVideoModel();

    CommerceModel getCommerceModel();

    int getContentCount();

    String getContentSource();

    String getContentType();

    String getContributionHotSpot();

    String getConversationId();

    CoverPublishModel getCoverPublishModel();

    Object getData();

    Chapter getDraftChapter();

    EditChallengeModel getEditChallengeModel();

    EditContextModel getEditContextModel();

    EditPermissionModel getEditPermissionModel();

    EditReportModel getEditReportModel();

    FeatureConfig getFeatureConfig();

    String getHotSpotSentence();

    String getHotSpotTag();

    String getInfoStickerList();

    String getLatitude();

    String getLongitude();

    String getMicroAppId();

    MicroAppModel getMicroAppModel();

    AVMusic getMusic();

    String getMusicId();

    float getMusicVolume();

    NleCoverEditDraftModel getNleCoverEditDraftModel();

    String getNleData();

    String getOriginalResolution();

    PoiIndirect getPoiIndirect();

    POIModel getPoiModel();

    HashMap<String, String> getPoiServerMobParam();

    String getPrePage();

    String getPropIds();

    PublishModel getPublishModel();

    QuickStoryModel getQuickStoryModel();

    AVChallenge getRecordChallenge();

    String getSentenceId();

    String getShareFromKey();

    String getShareFromType();

    EditShareModel getShareModel();

    Integer getSmartVideoType();

    SocialData getSocialData();

    String getSpeed();

    String getStickerType();

    String getTabName();

    String getTagId();

    String getUploadId();

    AudioEffectParam getVeAudioEffectParam();

    float getVideoCoverStartTimeInMilliseconds();

    float getVideoCoverStartTimeInSeconds();

    int getVideoLength();

    VideoSyncStruct getVideoSyncStruct();

    float getVoiceVolume();

    String getZipUri();

    String gj();

    boolean gk();

    AnchorNoteModel gl();

    boolean gm();

    boolean gn();

    TranscodingModel go();

    ReactionParams gp();

    String gq();

    String gr();

    boolean gs();

    boolean hasLegalChapter();

    int hf();

    String hj();

    boolean hk();

    void hl(EventMapBuilder eventMapBuilder, PublishConfigModel publishConfigModel, boolean z, C0TL7 c0tl7);

    boolean hm();

    String hn();

    boolean ho();

    String hp();

    int hq();

    boolean hr();

    boolean hs();

    ArrayList<String> i9();

    /* renamed from: if, reason: not valid java name */
    MainBusinessContext mo15if();

    List<VideoFileInfo> ij();

    boolean ik();

    boolean il();

    void im(EventMapBuilder eventMapBuilder);

    boolean in();

    int io();

    boolean ip();

    boolean iq();

    boolean ir();

    EditScanModel is();

    boolean isFromCrash();

    boolean isFromNotes();

    boolean isFromNotesWithoutSkip();

    boolean isFromShoot();

    boolean isImageEditMode();

    boolean isLongVideo();

    Boolean isMuted();

    boolean isMvThemeVideoType();

    int isPrivate();

    boolean isSelfTone();

    boolean isSingleCreation();

    boolean isSlidesBigCover();

    GrootStickerModel jf();

    int jj();

    String jk();

    void jl(List<InteractStickerStruct> list);

    void jm(EventMapBuilder eventMapBuilder);

    int jn();

    boolean jo();

    void jp(LinkedHashMap<String, String> linkedHashMap);

    boolean jq();

    String jr();

    boolean js();

    boolean kf();

    boolean kj();

    String kk();

    boolean kl();

    boolean km();

    Integer kn();

    String ko();

    @Deprecated(message = "后续不用区分editorType了")
    int kp();

    ArrayList<TimeSpeedModelExtension> kq();

    ArrayList<String> kr();

    int ks();

    Integer lf();

    boolean lj();

    String lk();

    boolean ll();

    boolean lm();

    HashMap<String, String> ln();

    String lo();

    String lp();

    int lq(String str);

    String lr();

    int ls();

    String mf();

    String mj();

    void mk(JSONArray jSONArray);

    boolean ml();

    String mm();

    void mn();

    String mo();

    Integer mp();

    boolean mq();

    Integer mr();

    int ms();

    List<AVChallenge> nf();

    String nj();

    void nk(EventMapBuilder eventMapBuilder);

    boolean nl();

    boolean nm();

    boolean nn();

    boolean no();

    String np();

    boolean nq();

    boolean nr();

    String ns();

    boolean of();

    boolean oj();

    String ok();

    AVUploadMiscInfoStruct ol();

    void om();

    String on();

    void oo(AnchorStage anchorStage, C0TKL c0tkl);

    void op(EventMapBuilder eventMapBuilder);

    Boolean oq();

    int or();

    Integer os();

    String pf();

    boolean pj();

    QuestionInfoModel pk();

    void pl(EventMapBuilder eventMapBuilder);

    int pm();

    boolean pn();

    String po();

    boolean pp();

    List<InfiniAdvanceEditEffectData> pq();

    String pr();

    GrootModelResultStruct<GrootDetailInfoStruct> ps();

    String qf();

    boolean qj();

    String qk();

    int ql();

    DynamicTemplateInfo qm();

    boolean qn();

    boolean qo();

    String qp();

    String qq();

    boolean qr();

    boolean qs();

    String rf();

    void rj();

    boolean rk();

    EditPageSlideEffectMobModel rl();

    void rm(EventMapBuilder eventMapBuilder);

    int rn();

    String ro();

    void rp(EventMapBuilder eventMapBuilder);

    List<AVMusic> rq();

    String rr();

    void setNleData(String str);

    boolean sf();

    int sj();

    boolean sk();

    ImageTemplateModel sl();

    UploadNewMomentInfo sm();

    String sn();

    String so();

    void sp(EventMapBuilder eventMapBuilder);

    MultiSegmentPropExtra sq();

    Creation sr();

    boolean tf();

    String tj();

    boolean tk();

    boolean tl();

    boolean tm();

    void tn();

    InfiniNativeTextData to();

    boolean tp();

    boolean tq();

    String tr();

    ArrayList<String> uj();

    void uk(EventMapBuilder eventMapBuilder);

    int ul();

    String um();

    EditGameModel un();

    String uo();

    String up();

    boolean uq();

    boolean ur();

    int videoHeight();

    int videoWidth();

    String vj();

    String vk();

    VideoQualityParams vl();

    String vm();

    Integer vn();

    AppletXiguaPublishSaveInfo vo();

    String vp();

    boolean vq();

    void vr(EventMapBuilder eventMapBuilder);

    boolean wj();

    int wk();

    String wl();

    void wm(EventMapBuilder eventMapBuilder);

    String wn();

    RecordInspireModel wo();

    String wp();

    boolean wq();

    UploadSpeedInfo wr();

    int xj();

    ArrayList<String> xk();

    void xl(EventMapBuilder eventMapBuilder);

    boolean xm();

    boolean xn();

    Map<String, String> xo();

    String xp();

    boolean xq();

    void xr(LinkedHashMap<String, String> linkedHashMap, List<CreateAnchorInfo> list);

    String yj();

    boolean yk();

    boolean yl(String str);

    void ym(EventMapBuilder eventMapBuilder);

    boolean yn();

    boolean yo();

    int yp();

    boolean yq();

    NearbyModel yr();

    StickerInfo zi();

    void zj(LinkedHashMap<String, String> linkedHashMap);

    String zk();

    String zl();

    String zm();

    String zn();

    int zo();

    void zp();

    void zq();

    String zr();
}
