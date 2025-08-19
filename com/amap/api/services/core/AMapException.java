package com.amap.api.services.core;

import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes41.dex */
public class AMapException extends Exception {
    public int a;
    public String b;
    public String c;
    public int d;

    public int getErrorCode() {
        return this.d;
    }

    public int getErrorLevel() {
        return this.a;
    }

    public String getErrorMessage() {
        return this.c;
    }

    public String getErrorType() {
        return this.b;
    }

    public AMapException() {
        this.c = "";
        this.d = 1000;
    }

    public AMapException(String str) {
        super(str);
        this.d = 1000;
        this.c = str;
        a(str);
    }

    private void a(String str) {
        if ("用户签名未通过".equals(str)) {
            this.d = 1001;
            return;
        }
        if ("用户key不正确或过期".equals(str)) {
            this.d = 1002;
            return;
        }
        if ("请求服务不存在".equals(str)) {
            this.d = 1003;
            return;
        }
        if ("访问已超出日访问量".equals(str)) {
            this.d = 1004;
            return;
        }
        if ("用户访问过于频繁".equals(str)) {
            this.d = 1005;
            return;
        }
        if ("用户IP无效".equals(str)) {
            this.d = 1006;
            return;
        }
        if ("用户域名无效".equals(str)) {
            this.d = 1007;
            return;
        }
        if ("用户MD5安全码未通过".equals(str)) {
            this.d = 1008;
            return;
        }
        if ("请求key与绑定平台不符".equals(str)) {
            this.d = 1009;
            return;
        }
        if ("IP访问超限".equals(str)) {
            this.d = 1010;
            return;
        }
        if ("服务不支持https请求".equals(str)) {
            this.d = 1011;
            return;
        }
        if ("权限不足，服务请求被拒绝".equals(str)) {
            this.d = 1012;
            return;
        }
        if ("开发者删除了key，key被删除后无法正常使用".equals(str)) {
            this.d = 1013;
            return;
        }
        if ("请求服务响应错误".equals(str)) {
            this.d = 1100;
            return;
        }
        if ("引擎返回数据异常".equals(str)) {
            this.d = 1101;
            return;
        }
        if ("服务端请求链接超时".equals(str)) {
            this.d = 1102;
            return;
        }
        if ("读取服务结果超时".equals(str)) {
            this.d = 1103;
            return;
        }
        if ("请求参数非法".equals(str)) {
            this.d = 1200;
            return;
        }
        if ("缺少必填参数".equals(str)) {
            this.d = 1201;
            return;
        }
        if ("请求协议非法".equals(str)) {
            this.d = 1202;
            return;
        }
        if ("其他未知错误".equals(str)) {
            this.d = 1203;
            return;
        }
        if ("协议解析错误 - ProtocolException".equals(str)) {
            this.d = 1801;
            return;
        }
        if ("socket 连接超时 - SocketTimeoutException".equals(str)) {
            this.d = 1802;
            return;
        }
        if ("url异常 - MalformedURLException".equals(str)) {
            this.d = 1803;
            return;
        }
        if ("未知主机 - UnKnowHostException".equals(str)) {
            this.d = 1804;
            return;
        }
        if ("无效的参数 - IllegalArgumentException".equals(str)) {
            this.d = 1901;
            return;
        }
        if ("http或socket连接失败 - ConnectionException".equals(str)) {
            this.d = 1806;
            return;
        }
        if ("IO 操作异常 - IOException".equals(str)) {
            this.d = 1902;
            return;
        }
        if ("空指针异常 - NullPointException".equals(str)) {
            this.d = 1903;
            return;
        }
        if ("tableID格式不正确不存在".equals(str)) {
            this.d = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            return;
        }
        if ("ID不存在".equals(str)) {
            this.d = 2001;
            return;
        }
        if ("服务器维护中".equals(str)) {
            this.d = 2002;
            return;
        }
        if ("key对应的tableID不存在".equals(str)) {
            this.d = 2003;
            return;
        }
        if ("找不到对应的userid信息,请检查您提供的userid是否存在".equals(str)) {
            this.d = 2100;
            return;
        }
        if ("App key未开通“附近”功能,请注册附近KEY".equals(str)) {
            this.d = 2101;
            return;
        }
        if ("规划点（包括起点、终点、途经点）不在中国陆地范围内".equals(str)) {
            this.d = 3000;
            return;
        }
        if ("规划点（起点、终点、途经点）附近搜不到路".equals(str)) {
            this.d = 3001;
            return;
        }
        if ("路线计算失败，通常是由于道路连通关系导致".equals(str)) {
            this.d = 3002;
            return;
        }
        if ("起点终点距离过长".equals(str)) {
            this.d = 3003;
            return;
        }
        if ("已开启自动上传".equals(str)) {
            this.d = 2200;
            return;
        }
        if ("USERID非法".equals(str)) {
            this.d = 2201;
            return;
        }
        if ("NearbyInfo对象为空".equals(str)) {
            this.d = 2202;
            return;
        }
        if ("两次单次上传的间隔低于7秒".equals(str)) {
            this.d = 2203;
            return;
        }
        if ("Point为空，或与前次上传的相同".equals(str)) {
            this.d = 2204;
            return;
        }
        if ("短串分享认证失败".equals(str)) {
            this.d = ReportExperiment.REPORT_RANDOM_MAX;
            return;
        }
        if ("短串请求失败".equals(str)) {
            this.d = 4001;
            return;
        }
        if ("用户签名未通过".equals(str)) {
            this.d = 4002;
            return;
        }
        if ("未知错误".equals(str)) {
            this.d = 1900;
            this.b = "CLIENT_UNKNOWN_ERROR";
            return;
        }
        if ("避让区域点个数超限".equals(str)) {
            this.d = 1812;
            return;
        }
        if ("关键字过长".equals(str)) {
            this.d = 1813;
            return;
        }
        if ("避让区域大小超限".equals(str)) {
            this.d = 1811;
            return;
        }
        if ("避让区域个数超限".equals(str)) {
            this.d = 1810;
        } else if ("途经点个数超限".equals(str)) {
            this.d = 1809;
        } else {
            this.d = 1800;
            this.b = "AMAP_CLIENT_ERRORCODE_MISSSING";
        }
    }

    public AMapException(String str, int i, String str2) {
        super(str);
        this.d = 1000;
        this.c = str;
        this.a = i;
        this.b = str2;
        a(str);
    }

    public AMapException(String str, int i, String str2, int i2) {
        this(str);
        this.c = str;
        this.a = i;
        this.b = str2;
        this.d = i2;
    }
}
