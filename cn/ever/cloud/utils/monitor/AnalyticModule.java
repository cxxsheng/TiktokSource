package cn.ever.cloud.utils.monitor;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.tt.miniapphost.AppbrandHostConstants;

/* loaded from: classes49.dex */
public abstract class AnalyticModule extends ModuleConfig {
    public static final ModuleConfig ACCOUNT_SECURITY;
    public static final ModuleConfig BACKUP;
    public static final ModuleConfig DEEP_LINK;
    public static final ModuleConfig HOME_PAGE;
    public static final ModuleConfig HOME_PAGE_ALBUMS;
    public static final ModuleConfig HOME_PAGE_ASSISTANT;
    public static final ModuleConfig HOME_PAGE_FEED;
    public static final ModuleConfig HOME_PAGE_LIB;
    public static final ModuleConfig HOME_PAGE_NO_BACKUP;
    public static final ModuleConfig HOME_PAGE_STORIES;
    public static final ModuleConfig LOGIN;
    public static final ModuleConfig MEMBER;
    public static final ModuleConfig MOMENT;
    public static final ModuleConfig MULTI_SELECTOR;
    public static final ModuleConfig OTHER_SETTINGS;
    public static final ModuleConfig PAGE;
    public static final ModuleConfig PHOTO_FILTER;
    public static final ModuleConfig PREVIEW;
    public static final ModuleConfig SEARCH;
    public static final ModuleConfig SETTINGS;
    public static final ModuleConfig SHARE_GUIDE;
    public static final ModuleConfig SHARE_PUBLISH;
    public static final ModuleConfig SHARE_SPACE;
    public static final ModuleConfig SHARE_SPACE_INVITE_PAGE;
    public static final ModuleConfig SHARE_SPACE_LIST;
    public static final ModuleConfig SHARE_SPACE_MENU;
    public static final ModuleConfig SHARE_SPACE_SETTING;
    public static final ModuleConfig SHARE_SPACE_TAB;
    public static final ModuleConfig SHARE_STORAGE_PAGE;
    public static final ModuleConfig STATUS_BAR;
    public static final ModuleConfig SYNC_SETTINGS;
    public static final ModuleConfig TRANSMISSION;
    public static final ModuleConfig TRASH;

    public static class ShareGuide extends AnalyticModule {
        public ShareGuide() {
            super("shareGuide", false);
            register("guide", new String[0]);
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class DeepLink extends AnalyticModule {
        public DeepLink() {
            super("deepLink", false);
            register("handleSchema", "handled", AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class HomePage extends AnalyticModule {
        public HomePage() {
            super("homePage", false);
            register("enter", "member");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class HomePageNoBackup extends AnalyticModule {
        public HomePageNoBackup() {
            super("homePageNoBackup", false);
            register("enter", "number");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class Page extends AnalyticModule {
        public Page() {
            super("page", false);
            register("pageStay", "currentPage", "duration");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class ShareSpaceList extends AnalyticModule {
        public ShareSpaceList() {
            super("shareSpaceList", false);
            register("showPreviewPage", "type", "source", "status");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class ShareSpaceTab extends AnalyticModule {
        public ShareSpaceTab() {
            super("shareSpaceTab", false);
            register("enter", new String[0]);
            register("clickSpaceList", new String[0]);
            register("clickMenu", new String[0]);
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class ShareStoragePage extends AnalyticModule {
        public ShareStoragePage() {
            super("shareStoragePage", false);
            register("enter", "status");
            register("clickCreateShare", new String[0]);
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class StatusBar extends AnalyticModule {
        public StatusBar() {
            super("statusBar", false);
            register("show", "status");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class Trash extends AnalyticModule {
        public Trash() {
            super("trash", false);
            register("enter", "source");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class Backup extends AnalyticModule {
        public Backup() {
            super("backup", false);
            register("info", "assetsSize", "assetsLocalOnly", "assetsLocalAndCloud", "assetsCloudOnly", "assetsNeedBackup", "autoBackup", "spaceCount", "backupState", "backupRemainCount");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class HomePageFeed extends AnalyticModule {
        public HomePageFeed() {
            super("homePageFeed", false);
            register("enter", "id");
            register("likes", "source");
            register(UGCMonitor.EVENT_COMMENT, "source");
            register("message", new String[0]);
            register("enterFeed", new String[0]);
            register("inviteBar", "type", "id");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class HomePageLib extends AnalyticModule {
        public HomePageLib() {
            super("homePageLib", false);
            register("enter", "space");
            register("showStory", new String[0]);
            register("closeStory", new String[0]);
            register("clickMoreStory", new String[0]);
            register("clickStory", new String[0]);
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class HomePageStories extends AnalyticModule {
        public HomePageStories() {
            super("homePageStories", false);
            register("enter", "space");
            register("clickAll", "space");
            register("clickMemory", "space");
            register("clickStory", "space");
            register("clickStoryPlay", "space");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class Moment extends AnalyticModule {
        public Moment() {
            super("moment", true);
            register("topicsNumber", "type", "number", "photoCount", "duplicatedMomentCount", "duplicatedPhotoCount", "increasedMomentCount", "increasedPhotoCount");
            register("momentAssetImport", "initialSize");
            register("momentAssetImportResult", "size");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class OtherSettings extends AnalyticModule {
        public OtherSettings() {
            super("otherSettings", false);
            register("enter", new String[0]);
            register("account", new String[0]);
            register("logout", "type");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class Search extends AnalyticModule {
        public Search() {
            super("search", false);
            register("enter", "id");
            register("result", "status");
            register("text", "id");
            register("confirm", "source");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class ShareSpace extends AnalyticModule {
        public ShareSpace() {
            super("shareSpace", false);
            register("enter", "id", "name", "members", "assetsSize", "unread", "pin", "usageM", "updateTime", "activities", "peopleCount");
            register("invitePage", "source", "id");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class ShareSpaceInvitePage extends AnalyticModule {
        public ShareSpaceInvitePage() {
            super("shareSpaceInvitePage", false);
            register("copyInviteCode", "id");
            register("clickWX", "id");
            register("clickQQ", "id");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class ShareSpaceMenu extends AnalyticModule {
        public ShareSpaceMenu() {
            super("shareSpaceMenu", false);
            register("clickCreateSpace", "type", "source");
            register("clickEnterInviteCode", "type", "source");
            register("clickSpaceSetting", new String[0]);
            register("clickInviteMembers", new String[0]);
            register("clickMessages", new String[0]);
            register("clickSearch", new String[0]);
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class ShareSpaceSetting extends AnalyticModule {
        public ShareSpaceSetting() {
            super("shareSpaceSetting", false);
            register("enter", new String[0]);
            register("enterInvitePage", "source");
            register("setNickname", "type");
            register("clickTop", "status");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class AccountSecurity extends AnalyticModule {
        public AccountSecurity() {
            super("accountSecurity", false);
            register("bindPhone", new String[0]);
            register("changePhone", new String[0]);
            register("enterOldPhone", new String[0]);
            register("enterOldPhoneCode", new String[0]);
            register("enterBindNewPhone", new String[0]);
            register("bindNewPhone", new String[0]);
            register("changePassword", new String[0]);
            register("bindWX", "type");
            register("bindQQ", "type");
            register("deviceManagement", new String[0]);
            register("deviceOffline", new String[0]);
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class Member extends AnalyticModule {
        public Member() {
            super("member", false);
            register("enter", "source");
            register("clickMember", "type");
            register("clickBuy", "memberType", "memberNewType");
            register("confirmBuy", "duration", "memberType", "paymentAmount", "payChannel", "orderId", "memberNewType");
            register("showBuyResultPage", "duration", "memberType", "paymentAmount", "payChannel", "result", "failReason", "orderId", "memberNewType");
            register("clickUpgradeMember", "type");
            register("confirmUpgradeMember", "result", "failReason");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class MultiSelector extends AnalyticModule {
        public MultiSelector() {
            super("multiSelector", false);
            register("enter", "source");
            register("clickAll", "source");
            register("clickDelete", "source");
            register("clickAdd", "source");
            register("clickPublish", "source");
            register("clickShare", "source");
            register("clickDownload", "source");
            register("clickBackup", "source");
            register("clickFavorites", "source");
            register("clickHide", "source");
            register("clickEncrypt", "source");
            register("clickMovie", "source");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class PhotoFilter extends AnalyticModule {
        public PhotoFilter() {
            super("photoFilter", false);
            register("enter", "source");
            register("photoStatus", "status");
            register("viewBy", "status");
            register("orderBy", "status");
            register("mimeType", "status");
            register("noShow", "status");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class Settings extends AnalyticModule {
        public Settings() {
            super("settings", false);
            register("enter", new String[0]);
            register("clickProfile", new String[0]);
            register("clickSignin", new String[0]);
            register("signPopup", new String[0]);
            register("clickSyncSettings", new String[0]);
            register("clickVip", new String[0]);
            register("clickFeedback", new String[0]);
            register("clickStorage", new String[0]);
            register("clickShareStorage", new String[0]);
            register("clickStorageRule", "source");
            register("clickCreateShare", new String[0]);
            register("clickUseShare", new String[0]);
            register("clickToSyncSettings", new String[0]);
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class SharePublish extends AnalyticModule {
        public SharePublish() {
            super("sharePublish", false);
            register("enter", new String[0]);
            register("enterMainPage", "source");
            register("addPhoto", new String[0]);
            register("sorting", new String[0]);
            register("complete", UGCMonitor.TYPE_PHOTO, "text", "space", "at");
            register("clickAdd", new String[0]);
            register("clickPhoto", new String[0]);
            register("clickPhotomovie", new String[0]);
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class SyncSettings extends AnalyticModule {
        public SyncSettings() {
            super("syncSettings", false);
            register("switch", "status");
            register("mobileSwitch", "status");
            register("clickPeopleTab", new String[0]);
            register("clickLocalTab", new String[0]);
            register("clickPersonalTab", new String[0]);
            register("clickPeopleSwitch", "status");
            register("clickLocalSwitch", "status");
            register("clickPersonalSwitch", "status");
            register("albumSyncSwitch", "status", "type");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class Transmission extends AnalyticModule {
        public Transmission() {
            super("transmission", false);
            register("enter", new String[0]);
            register("clickUploadTab", new String[0]);
            register("showUploadError", new String[0]);
            register("clickUploadError", new String[0]);
            register("clickDownloadTab", new String[0]);
            register("clickSuspend", new String[0]);
            register("clickContinue", new String[0]);
            register("clickCleanUp", new String[0]);
            register("clickCancel", "type");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class HomePageAlbums extends AnalyticModule {
        public HomePageAlbums() {
            super("homePageAlbums", false);
            register("enter", "space");
            register("clickNewAlbum", "space", "type");
            register("clickOnePeople", "space");
            register("clickPeople", "space");
            register("clickPeopleSync", "space");
            register("clickEntityAlbum", "space");
            register("clickOneEntityAlbum", "space");
            register("clickPlaces", "space");
            register("clickOnePlaces", "space");
            register("clickLocal", "space");
            register("clickOneLocal", "space");
            register("clickLocalSync", "space");
            register("clickVideo", "space");
            register("clickScreenShots", "space");
            register("clickGif", "space");
            register("clickPersonal", "space");
            register("clickPersonalSync", "space");
            register("clickFavorites", "space");
            register("deletePersonal", "space");
            register("clickSort", "space", "type");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class HomePageAssistant extends AnalyticModule {
        public HomePageAssistant() {
            super("homePageAssistant", false);
            register("enter", new String[0]);
            register("freeSpace", new String[0]);
            register("freeSpacePopup", "type");
            register("noFreeSpacePopup", new String[0]);
            register("hide", new String[0]);
            register("clickPhotomovie", "id");
            register("photomovie", "source");
            register("switchTemplate", "id");
            register("savePhotomovie", "time");
            register("graphSelector", "source");
            register("sharePhotomovie", "type");
            register("secret", new String[0]);
            register("secretPasswordPanel", new String[0]);
            register("secretSetPassword", new String[0]);
            register("incorrectPasswordPopup", new String[0]);
            register("secretDecrypt", "source");
            register("secretDelete", "source");
            register("secretMove", new String[0]);
            register("musicAlbum", new String[0]);
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class Login extends AnalyticModule {
        public Login() {
            super("login", false);
            register("enter", "networkScene");
            register("getSmsCode", new String[0]);
            register("enterSmsCode", new String[0]);
            register("clickSmsCodeLogin", new String[0]);
            register("clickPassword", new String[0]);
            register("clickOtherLogin", new String[0]);
            register("clickWXLogin", new String[0]);
            register("clickQQLogin", new String[0]);
            register("oldUser", new String[0]);
            register("oldUserOtherLogin", new String[0]);
            register("enterBindPhone", new String[0]);
            register("skipBindPhone", new String[0]);
            register("bindPhone", new String[0]);
            register("enterPassword", new String[0]);
            register("clickPasswordLogin", new String[0]);
            register("clickForgetPassword", new String[0]);
            register("success", "user", "type");
            register("forgetPasswordGetSmsCode", new String[0]);
            register("forgetPasswordVerifySmsCode", new String[0]);
            register("resetPassword", new String[0]);
            register("graphicCode", "type");
            register("showOneClickLogin", new String[0]);
            register("clickOneClickLogin", new String[0]);
            register("clickPasswordOCL", new String[0]);
            register("clickSmsCodeOCL", new String[0]);
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class Preview extends AnalyticModule {
        public Preview() {
            super("preview", false);
            register("enter", "source");
            register("clickDelete", "source");
            register("clickAdd", "source");
            register("clickPublish", "source");
            register("clickShare", "source");
            register("clickDownload", "source");
            register("clickUpload", "source");
            register("clickFavorites", "source");
            register("clickHide", "source");
            register("clickInfo", "source", "type");
            register("showViewImage", "source");
            register("clickViewImage", "source");
            register("clickEncrypt", "source");
            register("playVideo", "source");
            register("enlarge", "source");
            register("back", new String[0]);
            register("clickMovie", "source");
            register("clickEdit", "source");
            register("note", "type");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    static {
        PREVIEW = new Preview();
        SHARE_GUIDE = new ShareGuide();
        BACKUP = new Backup();
        HOME_PAGE_NO_BACKUP = new HomePageNoBackup();
        LOGIN = new Login();
        HOME_PAGE = new HomePage();
        MOMENT = new Moment();
        PHOTO_FILTER = new PhotoFilter();
        ACCOUNT_SECURITY = new AccountSecurity();
        SEARCH = new Search();
        TRANSMISSION = new Transmission();
        OTHER_SETTINGS = new OtherSettings();
        SYNC_SETTINGS = new SyncSettings();
        MULTI_SELECTOR = new MultiSelector();
        MEMBER = new Member();
        HOME_PAGE_LIB = new HomePageLib();
        STATUS_BAR = new StatusBar();
        SHARE_SPACE_SETTING = new ShareSpaceSetting();
        SETTINGS = new Settings();
        HOME_PAGE_STORIES = new HomePageStories();
        SHARE_SPACE = new ShareSpace();
        SHARE_SPACE_INVITE_PAGE = new ShareSpaceInvitePage();
        HOME_PAGE_ASSISTANT = new HomePageAssistant();
        SHARE_SPACE_TAB = new ShareSpaceTab();
        HOME_PAGE_FEED = new HomePageFeed();
        TRASH = new Trash();
        HOME_PAGE_ALBUMS = new HomePageAlbums();
        DEEP_LINK = new DeepLink();
        SHARE_SPACE_LIST = new ShareSpaceList();
        SHARE_SPACE_MENU = new ShareSpaceMenu();
        PAGE = new Page();
        SHARE_PUBLISH = new SharePublish();
        SHARE_STORAGE_PAGE = new ShareStoragePage();
    }

    public AnalyticModule(String str) {
        super(str);
    }

    public AnalyticModule(String str, boolean z) {
        super(str, z);
    }
}
