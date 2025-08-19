package com.byted.cast.proxy;

/* loaded from: classes41.dex */
public class Config {
    public String appId;
    public String appSecret;
    public String deviceId;
    public int discardFrameDelay;
    public String domain;
    public boolean enableDebug;
    public boolean isAVFrameOpt;
    public boolean isOpenInputOpt;
    public ILogger logger;
    public IMonitor monitor;
    public INetwork network;
    public int queueLength;
    public IServerListener serverListener;
    public int socketBufferLength;
    public int socketTimeout;
    public boolean switchSocketOptimization = true;
    public CastProxyType type;

    public String getAppId() {
        return this.appId;
    }

    public String getAppSecret() {
        return this.appSecret;
    }

    public CastProxyType getCastProxyType() {
        return this.type;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public int getDiscardFrameDelay() {
        return this.discardFrameDelay;
    }

    public ILogger getLogger() {
        return this.logger;
    }

    public IMonitor getMonitor() {
        return this.monitor;
    }

    public INetwork getNetwork() {
        return this.network;
    }

    public String getProxy() {
        return this.domain;
    }

    public int getQueueLength() {
        return this.queueLength;
    }

    public IServerListener getServerListener() {
        return this.serverListener;
    }

    public int getSocketBufferLength() {
        return this.socketBufferLength;
    }

    public int getSocketTimeout() {
        return this.socketTimeout;
    }

    public boolean getSwitchSocketOptimization() {
        return this.switchSocketOptimization;
    }

    public boolean isAVFrameOpt() {
        return this.isAVFrameOpt;
    }

    public boolean isEnableDebug() {
        return this.enableDebug;
    }

    public boolean isOpenInputOpt() {
        return this.isOpenInputOpt;
    }

    public static class Builder {
        public String appId;
        public String appSecret;
        public String deviceId;
        public int discardFrameDelay;
        public String domain;
        public boolean enableDebug;
        public boolean isAVFrameOpt;
        public boolean isOpenInputOpt;
        public ILogger logger = new ILogger() { // from class: com.byted.cast.proxy.Config.Builder.1
            @Override // com.byted.cast.proxy.ILogger
            public void onDebug(String str, String str2) {
            }

            @Override // com.byted.cast.proxy.ILogger
            public void onError(String str, String str2) {
            }

            @Override // com.byted.cast.proxy.ILogger
            public void onError(String str, String str2, Throwable th) {
            }

            @Override // com.byted.cast.proxy.ILogger
            public void onInfo(String str, String str2) {
            }

            @Override // com.byted.cast.proxy.ILogger
            public void onVerbose(String str, String str2) {
            }

            @Override // com.byted.cast.proxy.ILogger
            public void onWarn(String str, String str2) {
            }
        };
        public IMonitor monitor;
        public INetwork network;
        public int queueLength;
        public IServerListener serverListener;
        public int socketBufferLength;
        public int socketTimeout;
        public boolean switchSocketOptimization;
        public CastProxyType type;

        public Config build() {
            Config config = new Config();
            config.appId = this.appId;
            config.appSecret = this.appSecret;
            config.deviceId = this.deviceId;
            config.enableDebug = this.enableDebug;
            config.monitor = this.monitor;
            config.serverListener = this.serverListener;
            config.network = this.network;
            config.discardFrameDelay = this.discardFrameDelay;
            config.socketTimeout = this.socketTimeout;
            config.socketBufferLength = this.socketBufferLength;
            config.queueLength = this.queueLength;
            config.switchSocketOptimization = this.switchSocketOptimization;
            config.isAVFrameOpt = this.isAVFrameOpt;
            config.isOpenInputOpt = this.isOpenInputOpt;
            config.logger = this.logger;
            config.domain = this.domain;
            config.type = this.type;
            return config;
        }

        public Builder appId(String str) {
            this.appId = str;
            return this;
        }

        public Builder appSecret(String str) {
            this.appSecret = str;
            return this;
        }

        public Builder castProxyType(CastProxyType castProxyType) {
            this.type = castProxyType;
            return this;
        }

        public Builder deviceId(String str) {
            this.deviceId = str;
            return this;
        }

        public Builder discardFrameDelay(int i) {
            this.discardFrameDelay = i;
            return this;
        }

        public Builder enableDebug(boolean z) {
            this.enableDebug = z;
            return this;
        }

        public Builder isAVFrameOpt(boolean z) {
            this.isAVFrameOpt = z;
            return this;
        }

        public Builder isOpenInputOpt(boolean z) {
            this.isOpenInputOpt = z;
            return this;
        }

        public Builder logger(ILogger iLogger) {
            this.logger = iLogger;
            return this;
        }

        public Builder monitor(IMonitor iMonitor) {
            this.monitor = iMonitor;
            return this;
        }

        public Builder network(INetwork iNetwork) {
            this.network = iNetwork;
            return this;
        }

        public Builder proxy(String str) {
            this.domain = str;
            return this;
        }

        public Builder queueLength(int i) {
            this.queueLength = i;
            return this;
        }

        public Builder serverListener(IServerListener iServerListener) {
            this.serverListener = iServerListener;
            return this;
        }

        public Builder socketBufferLength(int i) {
            this.socketBufferLength = i;
            return this;
        }

        public Builder socketTimeout(int i) {
            this.socketTimeout = i;
            return this;
        }

        public Builder switchSocketOptimization(boolean z) {
            this.switchSocketOptimization = z;
            return this;
        }
    }
}
