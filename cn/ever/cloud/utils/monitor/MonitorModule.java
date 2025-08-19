package cn.ever.cloud.utils.monitor;

import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.tt.miniapphost.AppbrandHostConstants;

/* loaded from: classes6.dex */
public abstract class MonitorModule extends ModuleConfig {
    public static final ModuleConfig ALBUM_SERVICE;
    public static final ModuleConfig ASSET_SERVICE;
    public static final ModuleConfig BACKUP;
    public static final ModuleConfig DOWNLOAD;
    public static final ModuleConfig EP_ERROR;
    public static final ModuleConfig NETWORK;
    public static final ModuleConfig SYNC;
    public static final ModuleConfig USER;

    public static class AlbumService extends MonitorModule {
        public AlbumService() {
            super("albumService", true);
            register("getAlbums", "durationMs");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class AssetService extends MonitorModule {
        public AssetService() {
            super("assetService", true);
            register("fetchAssets", "durationMs");
            register("getVideoPlayer", "failedCount");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class Backup extends MonitorModule {
        public Backup() {
            super("backup", true);
            register("singleAssetBackupResult", "spaceId", "code", "message", "durationMs", "speed", "uploadPass");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class Network extends MonitorModule {
        public Network() {
            super("network", true);
            register("request", AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "code", "message");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class User extends MonitorModule {
        public User() {
            super("user", true);
            register("userStorage", "usage", "quota");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class Download extends MonitorModule {
        public Download() {
            super("download", true);
            register("singleAssetDownloadResult", "spaceId", "code", "message", "durationMs", "md5", "fileSize", "speed", "mediaId", "downloadPass");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public static class Sync extends MonitorModule {
        public Sync() {
            super(SyncSampleEntry.TYPE, true);
            register("pullRequest", "code", "durationMs", "assets", "tags");
            register("pullError", "code", "message");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    static {
        BACKUP = new Backup();
        DOWNLOAD = new Download();
        EP_ERROR = new EpError();
        ASSET_SERVICE = new AssetService();
        SYNC = new Sync();
        ALBUM_SERVICE = new AlbumService();
        USER = new User();
        NETWORK = new Network();
    }

    public static class EpError extends MonitorModule {
        public EpError() {
            super("epError", true);
            register("epError", "errorCode", "detailMessage");
            register("DBUpsertError", "tableName");
            register("clientError", "errorCode", "detailMessage", "jTotalMem", "jMaxMem", "jUsedRatio", "sysUsedMem", "sysMaxMem", "sysUsedRatio", "nativeUsedMem", "nativeMaxMem", "nativeUsedRatio");
            register("serverError", "errorCode", "detailMessage");
            register("bizException", "errorCode", "detailMessage");
        }

        @Override // cn.ever.cloud.utils.monitor.ModuleConfig
        public void register(String str, String... strArr) {
            super.register(str, strArr);
        }
    }

    public MonitorModule(String str) {
        super(str);
    }

    public MonitorModule(String str, boolean z) {
        super(str, z);
    }
}
